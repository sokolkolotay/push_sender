package ru.netology.pusher

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import java.io.FileInputStream


fun main() {
    val options = FirebaseOptions.builder()
        .setCredentials(GoogleCredentials.fromStream(FileInputStream("fcm.json")))
        .build()

    FirebaseApp.initializeApp(options)

    //TODO убрать перед размещением в GitHub
    val token =
        "eNlWLFZSR1ejV19RPmOoPD:APA91bFXZybFX8lsaASl_fXniBEvNJDruZHiIRQoS-88KxBXh13pt_1aTriiull-9ugQVsGS2Ys8reyP34cp3e6UM5unO82AgRHoa16U7Po5FBLWoSNPchM"

    //Уведомление "Установлен новый лайк посту"
//    val messageLike = Message.builder()
//        .putData("action", "LIKE")
//        .putData("content", """{
//          "userId": 1,
//          "userName": "Vasiliy",
//          "postId": 2,
//          "postAuthor": "Netology"
//        }""".trimIndent()
//        )
//        .setToken(token)
//        .build()

    //Уведомление "Создан новый пост"
    val messageNewPost = Message.builder()
        .putData("action", "NEWPOST")
        .putData("content", """{
          "userId": 1,
          "userName": "Vasiliy",
          "postId": 2,
          "postAuthor": "Netology",
          "text": "Android — самая популярная OS. Поэтому разработчики мобильных приложений — одни из самых востребованных специалистов. Они проектируют интерфейсы и архитектуру для десятков разных устройств, внедряют новые фичи, адаптируют функциональность приложений."
        }""".trimMargin()
        )
        .setToken(token)
        .build()

//    FirebaseMessaging.getInstance().send(messageLike)
    FirebaseMessaging.getInstance().send(messageNewPost)
}
