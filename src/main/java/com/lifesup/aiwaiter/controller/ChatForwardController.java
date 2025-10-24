package com.lifesup.aiwaiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/socket")
public class ChatForwardController {
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    /**
     * API nhận message dạng String và gửi vào topic /topic/messages
     */
    @PostMapping("/forward")
    public ResponseEntity<?> socketForward(@RequestBody String content) {

        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System");
        message.put("content", content);

        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);
        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }

    // api thêm sửa xóa card
    @PostMapping("add-to-card")
    public ResponseEntity<?> addToCard(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-add-card");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }
    // api thêm sửa xóa card
    @PostMapping("delete-to-card")
    public ResponseEntity<?> deleteToCard(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-delete-card");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }
    // api thêm sửa xóa card
    @PostMapping("update-to-card")
    public ResponseEntity<?> updateToCard(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-delete-card");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }

    @PostMapping("payment")
    public ResponseEntity<?> paymentCard(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-payment-card");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }

    // api add guest

    @PostMapping("add-guest")
    public ResponseEntity<?> addGuest(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-add-guest");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }
    @PostMapping("edit-guest")
    public ResponseEntity<?> editGuest(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-edit-guest");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }
    @PostMapping("delete-guest")
    public ResponseEntity<?> deleteGuest(@RequestBody String content) {
        // ✅ Tạo payload JSON gửi ra WebSocket
        Map <String, Object> message = new HashMap<>();
        message.put("sender", "System-delete-guest");
        message.put("content", content);
        // ✅ Gửi broadcast tới tất cả client đang subscribe /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", message);

        Map<String, Object> dataReturn = new HashMap<>();
        dataReturn.put("status", 200);
        dataReturn.put("message", "Thành công");
        dataReturn.put("content", content);
        return ResponseEntity.ok(dataReturn);
    }

}
