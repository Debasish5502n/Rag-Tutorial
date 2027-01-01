package com.rag.tutorial.controller;

import com.rag.tutorial.service.PdfTextExtractorService;
import com.rag.tutorial.service.TextChunkingService;
import com.rag.tutorial.service.DocumentChunkService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pdf")
@CrossOrigin(origins = "http://localhost:5173")
public class PdfController {

    private final PdfTextExtractorService pdfTextExtractorService;
    private final TextChunkingService textChunkingService;
    private final DocumentChunkService documentChunkService;

    public PdfController(
            PdfTextExtractorService pdfTextExtractorService,
            TextChunkingService textChunkingService,
            DocumentChunkService documentChunkService) {

        this.pdfTextExtractorService = pdfTextExtractorService;
        this.textChunkingService = textChunkingService;
        this.documentChunkService = documentChunkService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<String, Object> uploadPdf(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a PDF.");
        }

        if (file.getOriginalFilename() == null ||
                !file.getOriginalFilename()
                        .toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException(
                    "Only PDF files are allowed.");
        }

        String extractedText =
                pdfTextExtractorService.extractText(file.getBytes());

        List<String> chunks =
                textChunkingService.splitText(extractedText);

        documentChunkService.saveChunks(
                file.getOriginalFilename(),
                chunks
        );

        return Map.of(
                "fileName", file.getOriginalFilename(),
                "characters", extractedText.length(),
                "totalChunks", chunks.size(),
                "message", "PDF uploaded and embeddings saved successfully"
        );
    }
}