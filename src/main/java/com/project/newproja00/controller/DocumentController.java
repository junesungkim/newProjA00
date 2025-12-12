package com.project.newproja00.controller;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


@RestController
public class DocumentController {
    @PostMapping("/generate-doc")
    public ResponseEntity<byte[]> generateDoc(@RequestParam("content")String content) {
        Document document = Jsoup.parse(content);
        System.out.println("아 왜 :" + document.toString());
        XWPFDocument doc = new XWPFDocument(); //.doc 파일을 만드는 객체
        for (Element element : document.body().children()) {
            if (element.tagName().equals("p")) {
                XWPFParagraph paragraph = doc.createParagraph();
                paragraph.createRun().setText(element.text());
            } else if (element.tagName().equals("br")) { //공백의 경우
                XWPFParagraph paragraph = doc.createParagraph();
                paragraph.createRun().addBreak();
            }
        }//여기까지가 메모리에 문서를 정의한부분 이제 아래에서 실제 파일로 적용
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            doc.write(out);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);//바이너리 타입인 경우 이미지나 파일등
            return new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

