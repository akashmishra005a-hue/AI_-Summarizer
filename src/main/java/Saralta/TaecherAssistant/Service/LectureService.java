package Saralta.TaecherAssistant.Service;

import org.springframework.stereotype.Service;

@Service
public class LectureService {

    private final StringBuilder lecture = new StringBuilder();

    public void addText(String text) {

        if (text != null && !text.isBlank()) {

            lecture.append(text).append(" ");
        }
    }

    public String getLecture() {

        return lecture.toString();
    }

    public void clearLecture() {

        lecture.setLength(0);
    }
}