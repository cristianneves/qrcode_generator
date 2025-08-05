package com.project.qrcode.generator.dto;

import org.springframework.web.bind.annotation.RequestBody;

public record QrCodeGenerateRequest(@RequestBody String text) {
}
