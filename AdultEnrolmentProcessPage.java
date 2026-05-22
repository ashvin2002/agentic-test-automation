import re
from collections.abc import Iterable
from pathlib import Path
import requests
from typing import Callable, Any


class ModelCallError(RuntimeError):
    pass

from config import (TARGET_MODEL_PROVIDER,
                    TARGET_MODEL_NVIDIA,
                    PROMPT_CLASSNAME,
                    NEMATRON_END_POINT,
                    GEMMA_END_POINT,
                    QWEN_END_POINT)

# def llm_client_call(provide :str, content: str):
    
#     if provide == "nemetron":
#         return _nemetron_chat(model=TARGET_MODEL_NVIDIA,content=content)
#     elif provide == "gemma":
#         return _gemma_chat(model=TARGET_MODEL_NVIDIA,content=content)
#     elif provide == "qwen":
#         return _qwen_chat(model=TARGET_MODEL_NVIDIA,content=content)
#     elif provide == "anthropic":
#         pass
#     else:
#         raise ValueError(f"Unknown provider: {provide}")
    
    
def llm_client_call(provider: str, content: str) -> Any:
    """
    Routes a content request to the appropriate LLM provider.

    This function acts as a central dispatcher. It maps provider names to 
    their respective chat functions and executes them. If a provider is 
    supported but not yet implemented (like Anthropic), or if the function 
    call fails, it raises an informative error.

    Args:
        provider (str): The name of the LLM service (e.g., 'gemma', 'qwen').
        content (str): The text prompt or content to send to the model.

    Returns:
        Any: The response object from the specific provider's chat function.

    Raises:
        ValueError: If the provider is unknown or unimplemented.
        RuntimeError: If the underlying chat function encounters an error.
    """

    # 1. Define the mapping of providers to functions
    # Using a dictionary is cleaner than long if/elif chains
    provider_map: dict[str, Callable] = {
        "nemetron": _nemetron_chat,
        "gemma": _gemma_chat,
        "qwen": _qwen_chat,
    }

    # 3. Retrieve the function from the map
    chat_func = provider_map.get(provider.lower())

    if not chat_func:
        raise ValueError(f"Unknown provider: {provider}. Supported: {list(provider_map.keys())}")

    # 4. Execute with error handling
    try:
        return chat_func(model=TARGET_MODEL_NVIDIA, content=content)
    except Exception as e:
        # Catching specific exceptions (like ConnectionError) is usually better, 
        # but here we wrap any failure for the caller to handle.
        raise RuntimeError(f"Failed to execute chat for provider '{provider}': {str(e)}") from e


def _nemetron_chat(model:str,content: str):
    """
    Call the Nemotron LLM API with the given content.
    Args:
        content (str): The prompt or content to send to the LLM.
    Returns:
        Any: The raw LLM text response object.
    """
    payload_vision = {
        "model": model,
        "messages": [
            {"role": "user", "content": content}
        ]
    }
    response = requests.post(
        NEMATRON_END_POINT, 
        json=payload_vision
        )
    # Placeholder for real API call
    return response


def _gemma_chat(model:str,content: str):
    """
    Call the Gemma LLM API with the given content.
    Args:
        content (str): The prompt or content to send to the LLM.
    Returns:
        Any: The raw LLM text response object.
    """
    
    payload = {
    "model" : "/root/.cache/huggingface/hub/gemma-4-31b-it",
    "messages" : [
        {"role":"user", "content": content}
    ]
    }
    
    response = requests.post(
        GEMMA_END_POINT, 
        json=payload
        )

    # Placeholder for real API call
    return response

def _qwen_chat(model:str,content: str):
    """
    Call the Qwen LLM API with the given content.
    Args:
        content (str): The prompt or content to send to the LLM.
    Returns:
        Any: The raw LLM text response object.
    """
    
    payload = {
        "model" : "/root/.cache/huggingface/hub/Qwen3-VL-235B-A22B-Instruct-FP8",
        "messages" : [
            {"role":"user", "content": content}
        ]
    }
    
    response = requests.post(
        QWEN_END_POINT, 
        json=payload
        )

    # Placeholder for real API call
    return response


def generate_class_name_from_intent(intent: str) -> str:
    messages: list[ChatCompletionMessageParam] = [
        {"role": "system", "content": PROMPT_CLASSNAME},
        {"role": "user", "content": f"Intent: {intent}"},
    ]

    output = groq_chat(
        model=TEXT_MODEL,
        messages=messages,
        temperature=0.0,
        max_tokens=32,
        operation="Page object class-name generation",
    )

    class_name = re.sub(r"[^A-Za-z]", "", output.strip())
    if not class_name.endswith("Page"):
        class_name += "Page"

    return class_name