package com.example.quanlysinhvien

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etStudentId: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var rvStudents: RecyclerView
    private lateinit var adapter: StudentAdapter
    
    private val students = mutableListOf<Student>()
    private var selectedPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
        
        // Add some sample data
        addSampleData()
    }

    private fun initViews() {
        etFullName = findViewById(R.id.etFullName)
        etStudentId = findViewById(R.id.etStudentId)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        rvStudents = findViewById(R.id.rvStudents)
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(
            students,
            onItemClick = { student ->
                selectStudent(student)
            },
            onDeleteClick = { position ->
                deleteStudent(position)
            }
        )
        rvStudents.layoutManager = LinearLayoutManager(this)
        rvStudents.adapter = adapter
    }

    private fun setupListeners() {
        btnAdd.setOnClickListener {
            addStudent()
        }

        btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    private fun addStudent() {
        val fullName = etFullName.text.toString().trim()
        val studentId = etStudentId.text.toString().trim()

        if (fullName.isEmpty() || studentId.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val student = Student(UUID.randomUUID().toString(), fullName, studentId)
        adapter.addStudent(student)
        clearInputs()
        Toast.makeText(this, "Đã thêm sinh viên", Toast.LENGTH_SHORT).show()
    }

    private fun updateStudent() {
        if (selectedPosition == -1) {
            Toast.makeText(this, "Vui lòng chọn sinh viên cần cập nhật", Toast.LENGTH_SHORT).show()
            return
        }

        val fullName = etFullName.text.toString().trim()
        val studentId = etStudentId.text.toString().trim()

        if (fullName.isEmpty() || studentId.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedStudent = Student(students[selectedPosition].id, fullName, studentId)
        adapter.updateStudent(selectedPosition, updatedStudent)
        clearInputs()
        selectedPosition = -1
        Toast.makeText(this, "Đã cập nhật sinh viên", Toast.LENGTH_SHORT).show()
    }

    private fun deleteStudent(position: Int) {
        adapter.removeStudent(position)
        if (selectedPosition == position) {
            clearInputs()
            selectedPosition = -1
        }
        Toast.makeText(this, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show()
    }

    private fun selectStudent(student: Student) {
        selectedPosition = students.indexOf(student)
        etFullName.setText(student.fullName)
        etStudentId.setText(student.studentId)
    }

    private fun clearInputs() {
        etFullName.text.clear()
        etStudentId.text.clear()
        selectedPosition = -1
    }

    private fun addSampleData() {
        students.add(Student(UUID.randomUUID().toString(), "Nguyễn Văn A", "20210001"))
        students.add(Student(UUID.randomUUID().toString(), "Trần Thị B", "20210002"))
        students.add(Student(UUID.randomUUID().toString(), "Lê Văn C", "20210003"))
        adapter.notifyDataSetChanged()
    }
}
