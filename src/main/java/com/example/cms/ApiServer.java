package com.example.cms;

import com.example.cms.service.SignService;
import com.example.cms.service.VerifyService;
import io.javalin.Javalin;
import org.json.JSONObject;

public class ApiServer {
    public static void main(String[] args) throws Exception {
        Javalin app = Javalin.create().start(7070);

        app.post("/sign", ctx -> {
            String jsonPayload = ctx.body();
            String cms = SignService.signJson(jsonPayload);
            ctx.json(new JSONObject().put("cms", cms).toString());
        });

        app.post("/verify", ctx -> {
            JSONObject input = new JSONObject(ctx.body());
            String cms = input.getString("cms");
            JSONObject result = VerifyService.verifyCms(cms);
            ctx.json(result.toString());
        });
    }
}
