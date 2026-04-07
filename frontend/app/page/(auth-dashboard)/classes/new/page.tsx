"use client";

import React, { useState, useEffect } from "react";
import Link from "next/link";
import { useRouter, useParams } from "next/navigation";
import { ChevronRight, Save, Loader2 } from "lucide-react";

// UI Components
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";

// Service & Types
import { classService } from "@/app/service/class/service"; 
import { IClass } from "@/app/types/class/type";
import { teacherService } from "@/app/service/teacher/service";
import { ITeacher } from "@/app/types/teacher/type";

export default function ClassFormPage() {
  const router = useRouter();
  const params = useParams(); 
  const classIdParam = params?.id as string;

  const [isSubmitting, setIsSubmitting] = useState(false);
  const [loadingData, setLoadingData] = useState(false);
  const [teachers, setTeachers] = useState<ITeacher[]>([]);
  const [loadingTeachers, setLoadingTeachers] = useState(false);

  // Thêm teacherId vào formData khởi tạo
  const [formData, setFormData] = useState<IClass>({
    classId: "",
    className: "",
    majorName: "",
    teacherId: "",    // ✨ QUAN TRỌNG: Thêm trường này để lọc Backend
    teacherName: "",  // ✨ Dùng để hiển thị giao diện
  });

  // 1. Fetch danh sách giảng viên để đổ vào Select
  useEffect(() => {
    const fetchTeachers = async () => {
      try {
        setLoadingTeachers(true);
        const data = await teacherService.getAll();
        setTeachers(data);
      } catch (error) {
        console.error("Lỗi khi lấy danh sách giảng viên:", error);
      } finally {
        setLoadingTeachers(false);
      }
    };
    fetchTeachers();
  }, []);

  // 2. Logic Fill dữ liệu khi ở chế độ Edit
  useEffect(() => {
    if (classIdParam) {
      const fetchDetail = async () => {
        try {
          setLoadingData(true);
          const data = await classService.getById(classIdParam);
          if (data) {
            setFormData({
              classId: data.classId || "",
              className: data.className || "",
              majorName: data.majorName || "",
              teacherId: data.teacherId || "",     // ✨ Lấy ID cũ
              teacherName: data.teacherName || "", // ✨ Lấy Tên cũ
            });
          }
        } catch (error) {
          alert("Không thể tải thông tin lớp học.");
        } finally {
          setLoadingData(false);
        }
      };
      fetchDetail();
    }
  }, [classIdParam]);

  const handleChange = (field: keyof IClass, value: string) => {
    setFormData((prev) => ({ ...prev, [field]: value }));
  };

  // ✨ Xử lý khi chọn Giảng viên từ Dropdown
  const handleTeacherChange = (teacherId: string) => {
    const selectedTeacher = teachers.find(t => t.teacherId === teacherId);
    if (selectedTeacher) {
      setFormData(prev => ({
        ...prev,
        teacherId: selectedTeacher.teacherId,      // Lưu ID để Backend findByTeacherId
        teacherName: selectedTeacher.teacherName   // Lưu Tên để hiển thị Table
      }));
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    // Validate đơn giản
    if (!formData.teacherId) {
        alert("Vui lòng chọn giảng viên hướng dẫn!");
        return;
    }

    setIsSubmitting(true);
    try {
      if (classIdParam) {
        await classService.update(classIdParam, formData);
        alert("Cập nhật lớp học thành công!");
      } else {
        await classService.create(formData);
        alert("Tạo lớp học mới thành công!");
      }
      router.push("/page/classes");
      router.refresh();
    } catch (error: any) {
      alert("Lỗi: " + error.message);
    } finally {
      setIsSubmitting(false);
    }
  };

  if (loadingData) {
    return (
      <div className="flex h-screen w-full items-center justify-center bg-gray-50">
          <Loader2 className="animate-spin text-teal-600 w-12 h-12" />
      </div>
    );
  }

  return (
    <div className="flex min-h-screen bg-gray-50 text-foreground">
      <main className="flex-1 p-8 max-w-4xl mx-auto">
        <nav className="flex items-center gap-2 text-sm mb-6 text-muted-foreground">
          <Link href="/page/classes" className="hover:text-teal-600 transition-colors">Lớp học</Link>
          <ChevronRight className="w-4 h-4" />
          <span className="text-gray-900 font-medium">
            {classIdParam ? "Sửa lớp học" : "Thêm lớp học mới"}
          </span>
        </nav>

        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900">
            {classIdParam ? `Chỉnh sửa lớp: ${formData.classId}` : "Tạo lớp học mới"}
          </h1>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="grid grid-cols-1 gap-6">
            <Card className="border-none shadow-sm">
              <CardHeader className="border-b bg-white/50">
                <CardTitle className="text-lg font-semibold text-teal-700">Thông tin cơ bản</CardTitle>
              </CardHeader>
              <CardContent className="space-y-6 pt-6">
                <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                  <div className="space-y-2">
                    <Label htmlFor="classId">Mã lớp học <span className="text-red-500">*</span></Label>
                    <Input
                      id="classId"
                      placeholder="VD: DTH21-01"
                      value={formData.classId}
                      onChange={(e) => handleChange("classId", e.target.value)}
                      required
                      disabled={isSubmitting}
                    />
                  </div>
                  <div className="space-y-2">
                    <Label htmlFor="majorName">Chuyên ngành <span className="text-red-500">*</span></Label>
                    <Input
                      id="majorName"
                      placeholder="VD: Kỹ thuật phần mềm"
                      value={formData.majorName}
                      onChange={(e) => handleChange("majorName", e.target.value)}
                      required
                      disabled={isSubmitting}
                    />
                  </div>
                </div>

                <div className="space-y-2">
                  <Label className="text-sm font-semibold">
                    Giảng viên hướng dẫn <span className="text-red-500">*</span>
                  </Label>
                  <Select
                    value={formData.teacherId} // ✨ Bind với teacherId thay vì teacherName
                    onValueChange={handleTeacherChange} // ✨ Gọi hàm handle đặc biệt
                    disabled={isSubmitting || loadingTeachers}
                  >
                    <SelectTrigger className="focus:ring-teal-500">
                      <SelectValue placeholder={loadingTeachers ? "Đ đang tải..." : "Chọn giảng viên phụ trách"} />
                    </SelectTrigger>
                    <SelectContent>
                      {teachers.map((teacher) => (
                        <SelectItem key={teacher.teacherId} value={teacher.teacherId}>
                          {teacher.teacherName} ({teacher.teacherId})
                        </SelectItem>
                      ))}
                    </SelectContent>
                  </Select>
                </div>
              </CardContent>
            </Card>
          </div>

          <div className="flex items-center justify-between mt-8 pt-6 border-t">
            <p className="text-xs text-muted-foreground italic">(*) Thông tin bắt buộc.</p>
            <div className="flex gap-4">
              <Button type="button" variant="outline" onClick={() => router.back()} disabled={isSubmitting}>
                Hủy bỏ
              </Button>
              <Button type="submit" className="bg-teal-600 hover:bg-teal-700 min-w-[160px]" disabled={isSubmitting}>
                {isSubmitting ? <Loader2 className="mr-2 h-4 w-4 animate-spin" /> : <Save className="mr-2 h-4 w-4" />}
                {classIdParam ? "Cập nhật lớp" : "Lưu lớp học"}
              </Button>
            </div>
          </div>
        </form>
      </main>
    </div>
  );
}