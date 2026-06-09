package Saralta.TaecherAssistant.Controller;

import Saralta.TaecherAssistant.Service.AIService;
import Saralta.TaecherAssistant.Service.LectureService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AIController {

    @Autowired
    private AIService aiService;

    @Autowired
    private LectureService lectureService;


    @PostMapping("/process-text")
    public Map<String, Object> processText(
            @RequestBody Map<String, String> req
    ) {

        String text = req.get("text");


        lectureService.addText(text);



        List<String> images =
                aiService.generateImages(text);



        String flow =
                aiService.generateFlow(text);

        return Map.of(

                "images", images,

                "flow", flow
        );
    }

    @GetMapping("/notes")
    public Map<String, String> getNotes() {

        String lecture =
                lectureService.getLecture();

        String notes =
                aiService.generateNotes(lecture);

        return Map.of(
                "notes",
                notes
        );
    }


    @GetMapping("/process-text")
    public Map<String, Object> test(
            @RequestParam String text
    ) {

        List<String> images =
                aiService.generateImages(text);

        String flow =
                aiService.generateFlow(text);

        return Map.of(

                "images", images,

                "flow", flow
        );
    }


    @GetMapping("/clear")
    public String clearLecture() {

        lectureService.clearLecture();

        return "Lecture cleared";
    }
}