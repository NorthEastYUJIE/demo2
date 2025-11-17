实验报告
课程   移动软件应用开发     实验名称    Android界面布局实验
专业___软件工程____________班级___3班 ______  学号__121052023079___  姓名 林高斌
实验日期：  2025  年  10 月  8 日
一、实验目的
完成线性布局，表格布局，约束性布局

二、实验内容
完成线性布局，表格布局，约束性布局

三、实验环境
Android studio

四、实验步骤
（1）设计好主界面：
主界面中包含四个实验的按钮，点击之后跳转到相应的实验界面：
![alt text](Mainactivityscreenshots.png)
代码：
package com.example.demo2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLinear = findViewById<android.widget.Button>(R.id.btn_linear)
        val btnTable = findViewById<android.widget.Button>(R.id.btn_table)
        val btnConstraint1 = findViewById<android.widget.Button>(R.id.btn_constraint1)
        val btnConstraint2 = findViewById<android.widget.Button>(R.id.btn_constraint2)

        btnLinear.setOnClickListener { startActivity(Intent(this, LinearActivity::class.java)) }
        btnTable.setOnClickListener { startActivity(Intent(this, TableActivity::class.java)) }
        btnConstraint1.setOnClickListener { startActivity(Intent(this, Constraint1Activity::class.java)) }
        btnConstraint2.setOnClickListener { startActivity(Intent(this, Constraint2Activity::class.java)) }
    }
}
（2）相应的设计一个个实验
线性：
![alt text](LinearActivityscreenshots.png)

代码：
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="#F8F8F8"
    android:padding="18dp">

    <TextView
        android:id="@+id/txt_header"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="LinearLayout Lab"
        android:textSize="22sp"
        android:textStyle="bold"
        android:paddingBottom="12dp"/>

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:orientation="vertical">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1"
            android:orientation="horizontal">

            <Button
                android:id="@+id/cell_00"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="A1"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_01"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="A2"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_02"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="A3"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_03"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="A4"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>
        </LinearLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1"
            android:orientation="horizontal">

            <Button
                android:id="@+id/cell_10"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="B1"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_11"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="B2"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_12"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="B3"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_13"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="B4"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>
        </LinearLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1"
            android:orientation="horizontal">

            <Button
                android:id="@+id/cell_20"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="C1"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_21"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="C2"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_22"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="C3"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_23"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="C4"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>
        </LinearLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1"
            android:orientation="horizontal">

            <Button
                android:id="@+id/cell_30"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="D1"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_31"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="D2"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_32"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="D3"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>

            <Button
                android:id="@+id/cell_33"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:layout_margin="4dp"
                android:text="D4"
                android:backgroundTint="#E0E0E0"
                android:textColor="#212121"
                android:textSize="16sp"/>
        </LinearLayout>
    </LinearLayout>
</LinearLayout>

表格：
![alt text](TableActivityscreenshots.png)

代码：
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#000000"
    android:padding="16dp"
    android:stretchColumns="1">

    <TableRow android:layout_marginBottom="16dp">
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Hello TableLayout"
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="#FFFFFF"
            android:layout_span="2"
            android:gravity="center"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Open..."
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"/>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Ctrl-O"
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:gravity="end"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Save..."
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"/>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Ctrl-S"
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:gravity="end"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Save As..."
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"/>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Ctrl-Shift-S"
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:gravity="end"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="X Import..."
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:layout_span="2"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="X Export..."
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"/>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Ctrl-E"
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:gravity="end"/>
    </TableRow>

    <TableRow>
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Quit"
            android:padding="8dp"
            android:textSize="16sp"
            android:textColor="#FFFFFF"
            android:layout_span="2"/>
    </TableRow>
</TableLayout>

约束性实验1：
![alt text](Constraint1Activityscreenshots.png)
代码：
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFF8F2"
    android:padding="18dp">

    <TextView
        android:id="@+id/title_bar"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:text="CalculatorLayout"
        android:textSize="22sp"
        android:textStyle="bold"
        android:gravity="center"
        android:paddingVertical="14dp"
        android:background="#FF6B6B"
        android:textColor="#FFFFFF"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

    <TextView
        android:id="@+id/hint_label"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:text="Input"
        android:textSize="15sp"
        android:paddingVertical="6dp"
        app:layout_constraintTop_toBottomOf="@id/title_bar"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        android:layout_marginTop="20dp"/>

    <TextView
        android:id="@+id/result_panel"
        android:layout_width="0dp"
        android:layout_height="56dp"
        android:text="0.0"
        android:textSize="26sp"
        android:gravity="end|center_vertical"
        android:paddingHorizontal="12dp"
        android:background="#FFE66D"
        android:textColor="#222831"
        app:layout_constraintTop_toBottomOf="@id/hint_label"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        android:layout_marginTop="8dp"/>

    <Button
        android:id="@+id/btn_7"
        style="@style/CalcBtn"
        android:text="7"
        app:layout_constraintTop_toBottomOf="@id/result_panel"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toStartOf="@id/btn_8"/>

    <Button
        android:id="@+id/btn_8"
        style="@style/CalcBtn"
        android:text="8"
        app:layout_constraintTop_toBottomOf="@id/result_panel"
        app:layout_constraintStart_toEndOf="@id/btn_7"
        app:layout_constraintEnd_toStartOf="@id/btn_9"/>

    <Button
        android:id="@+id/btn_9"
        style="@style/CalcBtn"
        android:text="9"
        app:layout_constraintTop_toBottomOf="@id/result_panel"
        app:layout_constraintStart_toEndOf="@id/btn_8"
        app:layout_constraintEnd_toStartOf="@id/btn_div"/>

    <Button
        android:id="@+id/btn_div"
        style="@style/CalcBtn.Operator"
        android:text="÷"
        app:layout_constraintTop_toBottomOf="@id/result_panel"
        app:layout_constraintStart_toEndOf="@id/btn_9"
        app:layout_constraintEnd_toEndOf="parent"/>

    <Button
        android:id="@+id/btn_4"
        style="@style/CalcBtn"
        android:text="4"
        app:layout_constraintTop_toBottomOf="@id/btn_7"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toStartOf="@id/btn_5"/>

    <Button
        android:id="@+id/btn_5"
        style="@style/CalcBtn"
        android:text="5"
        app:layout_constraintTop_toBottomOf="@id/btn_8"
        app:layout_constraintStart_toEndOf="@id/btn_4"
        app:layout_constraintEnd_toStartOf="@id/btn_6"/>

    <Button
        android:id="@+id/btn_6"
        style="@style/CalcBtn"
        android:text="6"
        app:layout_constraintTop_toBottomOf="@id/btn_9"
        app:layout_constraintStart_toEndOf="@id/btn_5"
        app:layout_constraintEnd_toStartOf="@id/btn_mul"/>

    <Button
        android:id="@+id/btn_mul"
        style="@style/CalcBtn.Operator"
        android:text="×"
        app:layout_constraintTop_toBottomOf="@id/btn_div"
        app:layout_constraintStart_toEndOf="@id/btn_6"
        app:layout_constraintEnd_toEndOf="parent"/>

    <Button
        android:id="@+id/btn_1"
        style="@style/CalcBtn"
        android:text="1"
        app:layout_constraintTop_toBottomOf="@id/btn_4"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toStartOf="@id/btn_2"/>

    <Button
        android:id="@+id/btn_2"
        style="@style/CalcBtn"
        android:text="2"
        app:layout_constraintTop_toBottomOf="@id/btn_5"
        app:layout_constraintStart_toEndOf="@id/btn_1"
        app:layout_constraintEnd_toStartOf="@id/btn_3"/>

    <Button
        android:id="@+id/btn_3"
        style="@style/CalcBtn"
        android:text="3"
        app:layout_constraintTop_toBottomOf="@id/btn_6"
        app:layout_constraintStart_toEndOf="@id/btn_2"
        app:layout_constraintEnd_toStartOf="@id/btn_plus"/>

    <Button
        android:id="@+id/btn_plus"
        style="@style/CalcBtn.Operator"
        android:text="+"
        app:layout_constraintTop_toBottomOf="@id/btn_mul"
        app:layout_constraintStart_toEndOf="@id/btn_3"
        app:layout_constraintEnd_toEndOf="parent"/>

    <Button
        android:id="@+id/btn_dot"
        style="@style/CalcBtn"
        android:text="."
        app:layout_constraintTop_toBottomOf="@id/btn_1"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toStartOf="@id/btn_0"/>

    <Button
        android:id="@+id/btn_0"
        style="@style/CalcBtn"
        android:text="0"
        app:layout_constraintTop_toBottomOf="@id/btn_2"
        app:layout_constraintStart_toEndOf="@id/btn_dot"
        app:layout_constraintEnd_toStartOf="@id/btn_eq"/>

    <Button
        android:id="@+id/btn_eq"
        style="@style/CalcBtn.Operator"
        android:text="="
        app:layout_constraintTop_toBottomOf="@id/btn_3"
        app:layout_constraintStart_toEndOf="@id/btn_0"
        app:layout_constraintEnd_toStartOf="@id/btn_sub"/>

    <Button
        android:id="@+id/btn_sub"
        style="@style/CalcBtn.Operator"
        android:text="−"
        app:layout_constraintTop_toBottomOf="@id/btn_plus"
        app:layout_constraintStart_toEndOf="@id/btn_eq"
        app:layout_constraintEnd_toEndOf="parent"/>

</androidx.constraintlayout.widget.ConstraintLayout>

约束性实验2：
![alt text](Constraint2Activityscreenshots.jpg)

代码：
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FAFAFA"
    android:padding="20dp">

    <!-- 顶部导航标签 -->
    <LinearLayout
        android:id="@+id/top_navigation"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:gravity="center"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <LinearLayout
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:gravity="center"
            android:layout_marginEnd="28dp">
            <ImageView
                android:layout_width="36dp"
                android:layout_height="36dp"
                android:src="@drawable/space_station_icon"
                android:layout_marginBottom="6dp"/>
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Station+"
                android:textSize="15sp"
                android:textStyle="bold"/>
        </LinearLayout>

        <LinearLayout
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:gravity="center"
            android:layout_marginEnd="28dp">
            <ImageView
                android:layout_width="36dp"
                android:layout_height="36dp"
                android:src="@drawable/rocket_icon"
                android:layout_marginBottom="6dp"/>
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Flights"
                android:textSize="15sp"
                android:textStyle="bold"/>
        </LinearLayout>

        <LinearLayout
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:gravity="center">
            <ImageView
                android:layout_width="36dp"
                android:layout_height="36dp"
                android:src="@drawable/rover_icon"
                android:layout_marginBottom="6dp"/>
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Rovers"
                android:textSize="15sp"
                android:textStyle="bold"/>
        </LinearLayout>
    </LinearLayout>

    <!-- 左卡片 EARTH -->
    <androidx.cardview.widget.CardView
        android:id="@+id/earth_card"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:cardCornerRadius="16dp"
        app:cardElevation="8dp"
        app:cardBackgroundColor="#66BB6A"
        app:layout_constraintTop_toBottomOf="@id/top_navigation"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toStartOf="@id/central_arrow"
        app:layout_constraintBottom_toTopOf="@id/radio_group"
        app:layout_constraintWidth_percent="0.32"
        app:layout_constraintHeight_percent="0.18">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:text="EARTH"
            android:textSize="26sp"
            android:textStyle="bold"
            android:textColor="#FFFFFF"
            android:gravity="center"/>
    </androidx.cardview.widget.CardView>

    <!-- 右卡片 MARS -->
    <androidx.cardview.widget.CardView
        android:id="@+id/mars_card"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:cardCornerRadius="16dp"
        app:cardElevation="8dp"
        app:cardBackgroundColor="#EF5350"
        app:layout_constraintTop_toBottomOf="@id/top_navigation"
        app:layout_constraintStart_toEndOf="@id/central_arrow"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/radio_group"
        app:layout_constraintWidth_percent="0.32"
        app:layout_constraintHeight_percent="0.18">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:text="MARS"
            android:textSize="26sp"
            android:textStyle="bold"
            android:textColor="#FFFFFF"
            android:gravity="center"/>
    </androidx.cardview.widget.CardView>

    <!-- 中间箭头图标 -->
    <ImageView
        android:id="@+id/central_arrow"
        android:layout_width="48dp"
        android:layout_height="48dp"
        android:src="@drawable/double_arrows"
        app:layout_constraintTop_toTopOf="@id/earth_card"
        app:layout_constraintBottom_toBottomOf="@id/earth_card"
        app:layout_constraintStart_toEndOf="@id/earth_card"
        app:layout_constraintEnd_toStartOf="@id/mars_card"/>

    <!-- 单程/往返选择 -->
    <RadioGroup
        android:id="@+id/radio_group"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:layout_marginTop="16dp"
        app:layout_constraintTop_toBottomOf="@id/earth_card"
        app:layout_constraintStart_toStartOf="parent">
        <RadioButton
            android:id="@+id/rb_one_way"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="One Way"
            android:checked="true"/>

        <RadioButton
            android:id="@+id/rb_round_trip"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Round Trip"
            android:layout_marginStart="12dp"/>
    </RadioGroup>

    <!-- 乘客数标签 -->
    <TextView
        android:id="@+id/traveller_label"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="2 Travellers"
        android:textSize="17sp"
        android:textStyle="bold"
        android:layout_marginTop="12dp"
        app:layout_constraintTop_toBottomOf="@id/radio_group"
        app:layout_constraintStart_toStartOf="@id/radio_group"/>

    <!-- 底部装饰图标 -->
    <LinearLayout
        android:id="@+id/decoration_row"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:gravity="center"
        android:layout_marginTop="24dp"
        app:layout_constraintTop_toBottomOf="@id/traveller_label"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/btn_depart">

        <ImageView
            android:layout_width="28dp"
            android:layout_height="28dp"
            android:src="@drawable/rocket_icon"
            android:layout_marginEnd="20dp"/>
        <ImageView
            android:layout_width="90dp"
            android:layout_height="90dp"
            android:src="@drawable/galaxy"/>
    </LinearLayout>

    <!-- 出发按钮 -->
    <Button
        android:id="@+id/btn_depart"
        android:layout_width="0dp"
        android:layout_height="56dp"
        android:text="DEPART"
        android:textSize="19sp"
        android:textStyle="bold"
        android:textColor="#FFFFFF"
        android:backgroundTint="#43A047"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>
</androidx.constraintlayout.widget.ConstraintLayout>

五、总结
遇到的问题及解决办法
约束布局警告：部分视图缺少垂直约束，通过补充完整约束链消除警告。
布局适配问题：依据实验要求重新设计约束关系，逐步调试确保各视图定位准确。
图片资源管理：建立统一命名规范，将图标按功能分类存放，减少重名与重复加载。
主要收获
熟练运用 ConstraintLayout 实现复杂网格与比例布局。
掌握线性、表格、约束三种布局的核心差异及适用场景。
形成可复用的布局设计流程：需求分解 → 约束建模 → 视觉微调 → 适配验证。

