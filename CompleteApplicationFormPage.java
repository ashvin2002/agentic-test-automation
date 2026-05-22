from config import get_image_paths
from pipeline import build_workflow, create_initial_state

def main() -> None:
    workflow = build_workflow()
    image_paths = get_image_paths()
    
    for image_path in image_paths:
        workflow.invoke(create_initial_state(image_path))
        print(f"Processed {image_path.name}")

    print(f"Workflow completed successfully for {len(image_paths)} image(s).")

if __name__ == "__main__":
    main()

    # import requests
    # from config import GEMMA_END_POINT,QWEN_END_POINT
    
    # content = "Hello, how are you?"

    # payload = {
    # "model" : "/root/.cache/huggingface/hub/gemma-4-31b-it",
    # "messages" : [
    #     {"role":"user", "content": content}
    # ]
    # }
    
    # response = requests.post(
    #     GEMMA_END_POINT, 
    #     json=payload
    #     )    
    
    
    # print("Response status code:", response.status_code)
    # print("Response content:", response.text)
    
    
    
    
    
    
    
    
    # from llm_client import nemetron_chat
    # import base64
    
    # from config import (
    # POM_OUTPUT_DIR,
    # PROMPT_POM,
    # PROMPT_SEMANTIC,
    # PROMPT_STEPS,
    # PROMPT_VISION,
    # PROMPT_CLASSNAME,
    # STEPS_OUTPUT_DIR,
    # TEXT_MODEL,
    # VISION_MODEL,
    # UI_STRUCTURE_OUTPUT_DIR
    # )
    
    # from io_utils import clean_model_output, parse_json_output, write_json_output, write_text_output
    # from pathlib import Path
    # from config import get_image_paths
    
    
    # image_path = get_image_paths()  # This will print the image paths being processed
    
    # from pipeline import create_initial_state
    
    # state = create_initial_state(image_path[0])

    
    # with open(state["image_path"] , "rb") as f:
    #     img_b64 = base64.b64encode(f.read()).decode("utf-8")
    
    # # response = self.llm.call_nemetron(f'{prompt_vision} <img src="data:image/png;base64,{img_b64}" />')
    # response = nemetron_chat(model = "nvidia/nemotron-nano-12b-v2-vl", content =f'{PROMPT_VISION} <img src="data:image/png;base64,{img_b64}" />')
    
    # data = str(response.json()['choices'][0]['message']['content'])
    
    # ui_json = clean_model_output(data)
    # parsed_ui_json = parse_json_output(ui_json, operation="Vision analysis")
    # write_json_output(Path(state["ui_structure_output_path"]), parsed_ui_json)

    # state["ui_structure_json"] = ui_json
    
    
    # #Semantic analysis
    # raw_response = nemetron_chat(model = "nvidia/nemotron-nano-12b-v2-vl", content =f'{PROMPT_SEMANTIC} {state["ui_structure_json"]}')
    # output = str(raw_response.json()['choices'][0]['message']['content'])
    
    # ui_semantics = clean_model_output(output)
    
    # parsed_ui_semantics = parse_json_output(
    #     ui_semantics,
    #     operation="UI semantics interpretation",
    #     required_keys=("intent",),
    #     required_string_keys=("intent",),
    #     )
        
    # write_json_output(Path(state["semantic_output_path"]), parsed_ui_semantics)

    # import json
    # state["ui_semantics_json"] = json.dumps(parsed_ui_semantics, indent=2)
    

    # # POM generation
    # raw_response = nemetron_chat(model = "nvidia/nemotron-nano-12b-v2-vl", content =f'{PROMPT_POM} {state["ui_semantics_json"]}')
    # output = str(raw_response.json()['choices'][0]['message']['content'])
    # page_object_code = clean_model_output(output)
    
    # parsed_ui_semantics = parse_json_output(
    #     state["ui_semantics_json"],
    #     operation="Semantic state validation",
    #     required_keys=("intent",),
    #     required_string_keys=("intent",),
    # )
    
    # # Get Class Name
    # raw_response = nemetron_chat(model = "nvidia/nemotron-nano-12b-v2-vl", content =f'{PROMPT_CLASSNAME} {state["ui_semantics_json"]}')
    # output = str(raw_response.json()['choices'][0]['message']['content'])
    # clean_output = clean_model_output(output)
    
    # import re
    # class_name = re.sub(r"[^A-Za-z]", "", clean_output.strip())
    # if not class_name.endswith("Page"):
    #     class_name += "Page"
    
    # write_text_output(POM_OUTPUT_DIR / f"{class_name}.java", page_object_code)
    
    # state["class_name"] = class_name
    # state["page_object_code"] = page_object_code
        
    
    # # Step Generation
    # raw_response = nemetron_chat(model = "nvidia/nemotron-nano-12b-v2-vl", content =f'{PROMPT_STEPS} {state["page_object_code"]}')
    # output = str(raw_response.json()['choices'][0]['message']['content'])
    # step_definitions_code = clean_model_output(output)
    # write_text_output(STEPS_OUTPUT_DIR / f"{class_name}Steps.java", step_definitions_code)
    # state["step_definitions_code"] = step_definitions_code
    
    
    

    
    
    
    # # class_name = generate_class_name_from_intent(parsed_ui_semantics["intent"])
    
    # # class_name = generate_class_name_from_intent(parsed_ui_semantics["intent"])
    

    
    
    # print("Hello, World!")
    
    