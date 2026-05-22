import base64
import json
import logging
from pathlib import Path
from typing import Any, cast

# Setup basic logging to track silent failures or debugging info
logger = logging.getLogger(__name__)

class ModelOutputValidationError(RuntimeError):
    """Custom exception raised when the model output fails validation or parsing."""
    pass

def normalize_semantic_output(parsed_object: dict[str, Any]) -> dict[str, Any]:
    """
    Standardizes the 'intent' field of a semantic interpretation object.
    
    It checks for intent in the following order of priority:
    1. The top-level 'intent' key.
    2. The top-level 'pageIntent' key.
    3. The 'intent' found within the first valid action in the 'actions' list.
    
    Args:
        parsed_object: The raw dictionary parsed from model output.
        
    Returns:
        A dictionary with a normalized 'intent' key if a valid one was found.
    """
    # Check primary intent
    intent = parsed_object.get("intent")
    if isinstance(intent, str) and intent.strip():
        return parsed_object

    # Fallback to pageIntent
    page_intent = parsed_object.get("pageIntent")
    if isinstance(page_intent, str) and page_intent.strip():
        normalized = dict(parsed_object)
        normalized["intent"] = page_intent.strip()
        return normalized

    # Fallback to the first action's intent
    actions = parsed_object.get("actions")
    if isinstance(actions, list):
        for action in actions:
            if isinstance(action, dict):
                action_intent = action.get("intent")
                if isinstance(action_intent, str) and action_intent.strip():
                    normalized = dict(parsed_object)
                    normalized["intent"] = action_intent.strip()
                    return normalized

    return parsed_object

def encode_image(path: Path) -> str:
    """
    Reads an image file and encodes it into a base64 string.
    
    Args:
        path: Path object pointing to the image file.
        
    Returns:
        A base64 encoded string of the image.
        
    Raises:
        FileNotFoundError: If the image path does not exist.
        IOError: If there is an issue reading the file.
    """
    try:
        with path.open("rb") as file_handle:
            return base64.b64encode(file_handle.read()).decode("utf-8")
    except Exception as e:
        logger.error(f"Failed to encode image at {path}: {e}")
        raise

def clean_model_output(text: str) -> str:
    """
    Removes Markdown code block formatting from the model's response text.
    
    Args:
        text: The raw string output from the model.
        
    Returns:
        A cleaned string stripped of triple backticks and language identifiers.
    """
    # Order matters: more specific tags first
    for tag in ["```json", "```java", "```"]:
        text = text.replace(tag, "")
    return text.strip()

def parse_json_output(
    raw_json: str,
    *,
    operation: str,
    required_keys: tuple[str, ...] = (),
    required_string_keys: tuple[str, ...] = (),
) -> dict[str, Any]:
    """
    Parses a JSON string and validates its structure and required fields.
    
    Args:
        raw_json: The string to be parsed into JSON.
        operation: A descriptive name of the operation for error reporting.
        required_keys: Keys that must exist in the resulting dictionary.
        required_string_keys: Keys that must exist and contain non-empty strings.
        
    Returns:
        A validated and normalized dictionary.
        
    Raises:
        ModelOutputValidationError: If JSON is malformed or validation fails.
    """
    try:
        parsed_json = json.loads(raw_json)
    except json.JSONDecodeError as error:
        raise ModelOutputValidationError(
            f"{operation} returned malformed JSON: {error.msg} "
            f"at line {error.lineno}, column {error.colno}."
        ) from error

    if not isinstance(parsed_json, dict):
        raise ModelOutputValidationError(f"{operation} must return a JSON object (got {type(parsed_json).__name__}).")

    parsed_object = cast(dict[str, Any], parsed_json)

    # Optional: logic-specific normalization
    if operation == "UI semantics interpretation":
        parsed_object = normalize_semantic_output(parsed_object)

    # Validate presence of general keys
    missing_keys = [key for key in required_keys if key not in parsed_object]
    if missing_keys:
        raise ModelOutputValidationError(
            f"{operation} is missing required key(s): {', '.join(sorted(missing_keys))}."
        )

    # Validate presence and type of string-specific keys
    invalid_string_keys = [
        key for key in required_string_keys
        if not isinstance(parsed_object.get(key), str) or not parsed_object[key].strip()
    ]
    
    if invalid_string_keys:
        raise ModelOutputValidationError(
            f"{operation} must include non-empty string value(s) for: {', '.join(sorted(invalid_string_keys))}."
        )

    return parsed_object

def write_json_output(path: Path, content: dict[str, Any]) -> None:
    """
    Writes a dictionary to a file in JSON format, creating directories if needed.
    
    Args:
        path: Destination Path object.
        content: Dictionary to be serialized.
    """
    try:
        path.parent.mkdir(parents=True, exist_ok=True)
        with path.open("w", encoding="utf-8") as file_handle:
            json.dump(content, file_handle, indent=2, ensure_ascii=False)
    except (IOError, OSError) as e:
        logger.error(f"Could not write JSON to {path}: {e}")
        raise

def write_text_output(path: Path, content: str) -> None:
    """
    Writes a string to a file, creating directories if needed.
    
    Args:
        path: Destination Path object.
        content: String content to write.
    """
    try:
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8")
    except (IOError, OSError) as e:
        logger.error(f"Could not write text to {path}: {e}")
        raise



# import base64
# import json
# from pathlib import Path
# from typing import Any, cast


# class ModelOutputValidationError(RuntimeError):
#     pass

# def normalize_semantic_output(parsed_object: dict[str, Any]) -> dict[str, Any]:
#     if isinstance(parsed_object.get("intent"), str) and parsed_object["intent"].strip():
#         return parsed_object

#     if isinstance(parsed_object.get("pageIntent"), str) and parsed_object["pageIntent"].strip():
#         normalized_object = dict(parsed_object)
#         normalized_object["intent"] = parsed_object["pageIntent"].strip()
#         return normalized_object

#     actions = parsed_object.get("actions")
#     if isinstance(actions, list):
#         typed_actions = cast(list[Any], actions)
#         for action in typed_actions:
#             if not isinstance(action, dict):
#                 continue

#             typed_action = cast(dict[str, Any], action)
#             action_intent = typed_action.get("intent")
#             if isinstance(action_intent, str) and action_intent.strip():
#                 normalized_object = dict(parsed_object)
#                 normalized_object["intent"] = action_intent.strip()
#                 return normalized_object

#     return parsed_object


# def encode_image(path: Path) -> str:
#     with path.open("rb") as file_handle:
#         return base64.b64encode(file_handle.read()).decode()


# def clean_model_output(text: str) -> str:
#     return text.replace("```json", "").replace("```java", "").replace("```", "").strip()


# def parse_json_output(
#     raw_json: str,
#     *,
#     operation: str,
#     required_keys: tuple[str, ...] = (),
#     required_string_keys: tuple[str, ...] = (),
# ) -> dict[str, Any]:
#     try:
#         parsed_json = json.loads(raw_json)
#     except json.JSONDecodeError as error:
#         raise ModelOutputValidationError(
#             f"{operation} returned malformed JSON: {error.msg} at line {error.lineno}, column {error.colno}."
#         ) from error

#     if not isinstance(parsed_json, dict):
#         raise ModelOutputValidationError(f"{operation} must return a JSON object.")

#     parsed_object = cast(dict[str, Any], parsed_json)

#     if operation == "UI semantics interpretation":
#         parsed_object = normalize_semantic_output(parsed_object)

#     missing_keys = [key for key in required_keys if key not in parsed_object]
#     if missing_keys:
#         missing_keys_text = ", ".join(sorted(missing_keys))
#         raise ModelOutputValidationError(
#             f"{operation} is missing required key(s): {missing_keys_text}."
#         )

#     invalid_string_keys: list[str] = []
#     for key in required_string_keys:
#         value = parsed_object.get(key)
#         if not isinstance(value, str) or not value.strip():
#             invalid_string_keys.append(key)

#     if invalid_string_keys:
#         invalid_keys_text = ", ".join(sorted(invalid_string_keys))
#         raise ModelOutputValidationError(
#             f"{operation} must include non-empty string value(s) for: {invalid_keys_text}."
#         )

#     return parsed_object


# def write_json_output(path: Path, content: dict[str, Any]) -> None:
#     path.parent.mkdir(parents=True, exist_ok=True)
#     with path.open("w", encoding="utf-8") as file_handle:
#         json.dump(content, file_handle, indent=2)


# def write_text_output(path: Path, content: str) -> None:
#     path.parent.mkdir(parents=True, exist_ok=True)
#     path.write_text(content, encoding="utf-8")