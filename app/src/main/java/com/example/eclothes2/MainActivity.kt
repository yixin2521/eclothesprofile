package com.example.eclothes2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProfileScreen(username = "YiXin")
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(username: String) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ───── Top Bar ─────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                Toast.makeText(context, "返回上一頁", Toast.LENGTH_SHORT).show()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back",
                    tint = Color(0xFF7A6A55)
                )
            }

            Text(
                text = username,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF7A6A55)
            )

            IconButton(onClick = {
                Toast.makeText(context, "開啟訊息", Toast.LENGTH_SHORT).show()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.chat),
                    contentDescription = "Message",
                    tint = Color(0xFF7A6A55)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ───── Profile Picture ─────
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(Color.LightGray)
                .clickable {
                    Toast.makeText(context, "更換頭貼", Toast.LENGTH_SHORT).show()
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile Picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(90.dp).clip(CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ───── Stats Row ─────
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem("貼文", "100")
            StatItem("粉絲", "100")
            StatItem("追蹤", "100")
            StatItem("互相追蹤", "100")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ───── Posts Grid (3x2) ─────
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PostImage(R.drawable.post1, context, "查看貼文 1")
                PostImage(R.drawable.post2, context, "查看貼文 2")
                PostImage(R.drawable.post3, context, "查看貼文 3")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PostImage(R.drawable.post4, context, "查看貼文 4")
                PostImage(R.drawable.post5, context, "查看貼文 5")
                PostImage(R.drawable.post6, context, "查看貼文 6")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // ───── Bottom Navigation Bar ─────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF7A6A55))
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                Toast.makeText(context, "回首頁", Toast.LENGTH_SHORT).show()
            }) {
                Icon(painter = painterResource(id = R.drawable.home), contentDescription = "Home", tint = Color.White)
            }
            IconButton(onClick = {
                Toast.makeText(context, "發新貼文", Toast.LENGTH_SHORT).show()
            }) {
                Icon(painter = painterResource(id = R.drawable.add), contentDescription = "New Post", tint = Color.White)
            }
            IconButton(onClick = {
                Toast.makeText(context, "開啟相機", Toast.LENGTH_SHORT).show()
            }) {
                Icon(painter = painterResource(id = R.drawable.camera), contentDescription = "Camera", tint = Color.White)
            }
            IconButton(onClick = {
                Toast.makeText(context, "帳號設定", Toast.LENGTH_SHORT).show()
            }) {
                Icon(painter = painterResource(id = R.drawable.person), contentDescription = "Profile Settings", tint = Color.White)
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(text = label, fontSize = 12.sp)
    }
}

@Composable
fun PostImage(resId: Int, context: android.content.Context, message: String) {
    Image(
        painter = painterResource(id = resId),
        contentDescription = "Post",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(100.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            }
    )
}
