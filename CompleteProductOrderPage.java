




from typing import TypedDict
from pathlib import Path

from config import (
    POM_OUTPUT_DIR,
    PROMPT_POM,
    PROMPT_SEMANTIC,
    PROMPT_STEPS,
    PROMPT_VISION,
    PROMPT_CLASSNAME,
    STEPS_OUTPUT_DIR,
)
import json

from io_utils import clean_model_output, parse_json_output, write_json_output, write_text_output

import base64
from llm.llm_client import TARGET_MODEL_PROVIDER,llm_client_call

class PipelineState(TypedDict):
    image_path: str
    image_stem: str
    image_base64: str
    ui_structure_json: str
    ui_semantics_json: str
    ui_structure_output_path: str
    semantic_output_path: str
    class_name: str
    page_object_code: str
    step_definitions_code: str
    
    
import base64
import json
import re
from pathlib import Path

# --- Helper to keep the nodes clean ---

def _extract_llm_content(response) -> str:
    """Helper to safely extract text content from the LLM response object."""
    try:
        return str(response.json()['choices'][0]['message']['content'])
    except (KeyError, IndexError, AttributeError) as e:
        raise RuntimeError(f"Failed to parse LLM response structure: {e}")

# --- Pipeline Nodes ---

def vision_node(state: PipelineState) -> PipelineState:
    """
    Encodes an image to Base64 and sends it to the LLM for initial UI structure analysis.
    
    This node reads the image from state['image_path'], constructs a multimodal 
    prompt, and parses the resulting JSON structure of the UI components.
    """
    try:
        # Encode image
        with open(state["image_path"], "rb") as f:
            img_b64 = base64.b64encode(f.read()).decode("utf-8")

        # Call LLM with image data
        prompt = f'{PROMPT_VISION} <img src="data:image/png;base64,{img_b64}" />'
        response = llm_client_call(TARGET_MODEL_PROVIDER, content=prompt)
        
        data = _extract_llm_content(response)
        ui_json = clean_model_output(data)
        
        # Parse and persist
        parsed_ui_json = parse_json_output(ui_json, operation="Vision analysis")
        write_json_output(Path(state["ui_structure_output_path"]), parsed_ui_json)

        state["ui_structure_json"] = ui_json
        return state

    except Exception as e:
        raise RuntimeError(f"Error in vision_node: {e}")


def semantic_node(state: PipelineState) -> PipelineState:
    """
    Interprets the functional intent of the UI components found in the vision stage.
    
    It takes the raw UI structure and enriches it with semantic meaning (intents),
    ensuring that the 'intent' key is present in the final output.
    """
    try:
        prompt = f'{PROMPT_SEMANTIC} {state["ui_structure_json"]}'
        raw_response = llm_client_call(TARGET_MODEL_PROVIDER, content=prompt)
        
        output = _extract_llm_content(raw_response)
        ui_semantics = clean_model_output(output)
        
        parsed_ui_semantics = parse_json_output(
            ui_semantics,
            operation="UI semantics interpretation",
            required_keys=("intent",),
            required_string_keys=("intent",),
        )
        
        write_json_output(Path(state["semantic_output_path"]), parsed_ui_semantics)
        state["ui_semantics_json"] = json.dumps(parsed_ui_semantics, indent=2)
        
        return state
    except Exception as e:
        raise RuntimeError(f"Error in semantic_node: {e}")


def pom_node(state: PipelineState) -> PipelineState:
    """
    Generates Page Object Model (POM) Java code and determines the class name.
    
    This node performs two LLM calls: one to generate the Java class body and
    another to decide on a clean, valid Java class name based on the UI intent.
    """
    try:
        # 1. Generate POM Code
        pom_prompt = f'{PROMPT_POM} {state["ui_semantics_json"]}'
        response_pom = llm_client_call(TARGET_MODEL_PROVIDER, content=pom_prompt)
        page_object_code = clean_model_output(_extract_llm_content(response_pom))

        # 2. Generate Class Name
        name_prompt = f'{PROMPT_CLASSNAME} {state["ui_semantics_json"]}'
        response_name = llm_client_call(TARGET_MODEL_PROVIDER, content=name_prompt)
        raw_name = clean_model_output(_extract_llm_content(response_name))
        
        # Clean the class name (Alphanumeric only + "Page" suffix)
        class_name = re.sub(r"[^A-Za-z0-9]", "", raw_name.strip())
        if not class_name.endswith("Page"):
            class_name += "Page"
        
        # Persist output
        write_text_output(POM_OUTPUT_DIR / f"{class_name}.java", page_object_code)
        
        state["class_name"] = class_name
        state["page_object_code"] = page_object_code
        return state
    except Exception as e:
        raise RuntimeError(f"Error in pom_node: {e}")


def steps_node(state: PipelineState) -> PipelineState:
    """
    Generates Cucumber/Step Definition Java code based on the generated POM.
    
    Links the UI actions described in the Page Object to test execution steps.
    """
    try:
        prompt = f'{PROMPT_STEPS} {state["page_object_code"]}'
        raw_response = llm_client_call(TARGET_MODEL_PROVIDER, content=prompt)
        
        output = _extract_llm_content(raw_response)
        step_definitions_code = clean_model_output(output)
        
        write_text_output(
            STEPS_OUTPUT_DIR / f"{state['class_name']}Steps.java", 
            step_definitions_code
        )
        
        state["step_definitions_code"] = step_definitions_code
        return state
    except Exception as e:
        raise RuntimeError(f"Error in steps_node: {e}")
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

# def vision_node(state: PipelineState) -> PipelineState:
    
#     with open(state["image_path"] , "rb") as f:
#         img_b64 = base64.b64encode(f.read()).decode("utf-8")

#     response = llm_client_call(TARGET_MODEL_PROVIDER, content =f'{PROMPT_VISION} <img src="data:image/png;base64,{img_b64}" />')

#     data = str(response.json()['choices'][0]['message']['content'])

#     ui_json = clean_model_output(data)
#     parsed_ui_json = parse_json_output(ui_json, operation="Vision analysis")
#     write_json_output(Path(state["ui_structure_output_path"]), parsed_ui_json)

#     state["ui_structure_json"] = ui_json
    
#     return state

# def semantic_node(state: PipelineState) -> PipelineState:
#     raw_response = llm_client_call(TARGET_MODEL_PROVIDER, content =f'{PROMPT_SEMANTIC} {state["ui_structure_json"]}')
#     # raw_response = nemetron_chat(content =f'{PROMPT_SEMANTIC} {state["ui_structure_json"]}'
#     #     )
    
#     output = str(raw_response.json()['choices'][0]['message']['content'])
    
#     ui_semantics = clean_model_output(output)
    
#     parsed_ui_semantics = parse_json_output(
#         ui_semantics,
#         operation="UI semantics interpretation",
#         required_keys=("intent",),
#         required_string_keys=("intent",),
#         )
        
#     write_json_output(Path(state["semantic_output_path"]), parsed_ui_semantics)

#     state["ui_semantics_json"] = json.dumps(parsed_ui_semantics, indent=2)
    
#     return state

# def pom_node(state: PipelineState) -> PipelineState:

#     raw_response = llm_client_call(TARGET_MODEL_PROVIDER,  content =f'{PROMPT_POM} {state["ui_semantics_json"]}')
#     output = str(raw_response.json()['choices'][0]['message']['content'])
#     page_object_code = clean_model_output(output)

#     parsed_ui_semantics = parse_json_output(
#         state["ui_semantics_json"],
#         operation="Semantic state validation",
#         required_keys=("intent",),
#         required_string_keys=("intent",),
#      )
    
#         # Get Class Name
#     raw_response = llm_client_call(TARGET_MODEL_PROVIDER,  content =f'{PROMPT_CLASSNAME} {state["ui_semantics_json"]}')
#     output = str(raw_response.json()['choices'][0]['message']['content'])
#     clean_output = clean_model_output(output)
    
#     import re
#     class_name = re.sub(r"[^A-Za-z]", "", clean_output.strip())
#     if not class_name.endswith("Page"):
#         class_name += "Page"
    
#     write_text_output(POM_OUTPUT_DIR / f"{class_name}.java", page_object_code)
    
#     state["class_name"] = class_name
#     state["page_object_code"] = page_object_code

#     return state

# def steps_node(state: PipelineState) -> PipelineState:
#     raw_response = llm_client_call(TARGET_MODEL_PROVIDER,  content =f'{PROMPT_STEPS} {state["page_object_code"]}')
    
#     output = str(raw_response.json()['choices'][0]['message']['content'])
#     step_definitions_code = clean_model_output(output)
#     write_text_output(STEPS_OUTPUT_DIR / f"{state['class_name']}Steps.java", step_definitions_code)
#     state["step_definitions_code"] = step_definitions_code
#     return state