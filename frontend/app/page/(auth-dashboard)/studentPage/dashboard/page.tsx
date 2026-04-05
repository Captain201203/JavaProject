"use client"

import { useState, useEffect, useMemo } from "react"
import { useRouter } from "next/navigation"
import { scoreService } from "@/app/service/score/service"
import { IScore } from "@/app/types/score/type"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table"
import { Loader2, BookOpen, Filter } from "lucide-react"

export default function StudentDashboard() {
  const [scores, setScores] = useState<IScore[]>([])
  const [loading, setLoading] = useState(true)
  const [selectedSemester, setSelectedSemester] = useState<string>("all")
  const router = useRouter()

  useEffect(() => {
    const studentId = localStorage.getItem("student_session")
    const token = localStorage.getItem("token")

    if (!studentId || !token) {
      router.push("/login")
      return
    }

    loadMyScores(studentId)
  }, [])

  const loadMyScores = async (id: string) => {
    try {
      setLoading(true)
      const data = await scoreService.getAll({ studentId: id })
      setScores(data || [])
    } catch (err) {
      console.error("Lỗi tải điểm:", err)
    } finally {
      setLoading(false)
    }
  }

  // 1. Lấy danh sách học kỳ duy nhất để đưa vào dropdown lọc
  const semesters = useMemo(() => {
    return Array.from(new Set(scores.map((s) => s.semester))).sort()
  }, [scores])

  // 2. Lọc danh sách điểm theo học kỳ được chọn
  const filteredScores = useMemo(() => {
    return selectedSemester === "all"
      ? scores
      : scores.filter((s) => s.semester === selectedSemester)
  }, [scores, selectedSemester])

  // 3. Tính GPA trung bình hệ 4.0 dựa trên danh sách đã lọc
  const averageGPA = useMemo(() => {
    if (filteredScores.length === 0) return "0.00"
    const total = filteredScores.reduce((acc, curr) => acc + (curr.gpa || 0), 0)
    return (total / filteredScores.length).toFixed(2)
  }, [filteredScores])

  if (loading) {
    return (
      <div className="flex h-screen items-center justify-center bg-slate-50">
        <Loader2 className="w-10 h-10 animate-spin text-teal-600" />
      </div>
    )
  }

  return (
    <div className="min-h-screen bg-slate-50 p-4 md:p-8">
      <div className="max-w-6xl mx-auto space-y-6">
        
        {/* Filter Section */}
        <div className="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
          <h1 className="text-2xl font-bold text-slate-800">Bảng Điểm Cá Nhân</h1>
          
          <div className="flex items-center gap-3 bg-white p-2 rounded-lg shadow-sm border">
            <Filter className="w-4 h-4 text-slate-400" />
            <select 
              className="bg-transparent text-sm font-medium outline-none text-slate-600 cursor-pointer"
              value={selectedSemester}
              onChange={(e) => setSelectedSemester(e.target.value)}
            >
              <option value="all">Tất cả học kỳ</option>
              {semesters.map((sem) => (
                <option key={sem} value={sem}>{sem}</option>
              ))}
            </select>
          </div>
        </div>

        {/* Scores Table */}
        <Card className="shadow-md border-none overflow-hidden">
          <CardHeader className="bg-white border-b flex flex-row items-center gap-2">
            <BookOpen className="text-teal-600" />
            <CardTitle className="text-teal-700">Kết quả học tập</CardTitle>
          </CardHeader>
          <CardContent className="p-0">
            <div className="overflow-x-auto">
              <Table>
                <TableHeader className="bg-slate-50">
                  <TableRow>
                    <TableHead className="w-[300px]">Môn Học</TableHead>
                    <TableHead>Học Kỳ</TableHead>
                    <TableHead className="text-center">KT1</TableHead>
                    <TableHead className="text-center">KT2</TableHead>
                    <TableHead className="text-center">Thi</TableHead>
                    <TableHead className="text-center">Trung Bình</TableHead>
                    <TableHead className="text-center font-bold">Điểm Chữ</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {filteredScores.length > 0 ? (
                    filteredScores.map((score, index) => (
                      <TableRow key={index} className="hover:bg-slate-50/50 transition-colors">
                        <TableCell className="font-medium">
                          {score.subjectName}
                          <div className="text-[10px] text-slate-400 uppercase tracking-tighter">
                            {score.subjectId}
                          </div>
                        </TableCell>
                        <TableCell className="text-slate-600 text-sm">{score.semester}</TableCell>
                        <TableCell className="text-center">{score.ex1Score}</TableCell>
                        <TableCell className="text-center">{score.ex2Score}</TableCell>
                        <TableCell className="text-center">{score.examScore}</TableCell>
                        <TableCell className="text-center font-semibold text-slate-700">
                          {score.finalScore?.toFixed(2)}
                        </TableCell>
                        <TableCell className="text-center">
                          <span className={`inline-flex items-center justify-center w-8 h-8 rounded-full font-bold text-xs shadow-sm
                            ${score.letterGrade?.startsWith('A') ? 'bg-green-100 text-green-700 border border-green-200' : 
                              score.letterGrade?.startsWith('B') ? 'bg-blue-100 text-blue-700 border border-blue-200' : 
                              score.letterGrade?.startsWith('C') ? 'bg-yellow-100 text-yellow-700 border border-yellow-200' :
                              'bg-slate-100 text-slate-700 border border-slate-200'}`}>
                            {score.letterGrade}
                          </span>
                        </TableCell>
                      </TableRow>
                    ))
                  ) : (
                    <TableRow>
                      <TableCell colSpan={7} className="text-center py-20 text-slate-400">
                        Không có dữ liệu điểm cho lựa chọn này.
                      </TableCell>
                    </TableRow>
                  )}
                </TableBody>
              </Table>
            </div>
          </CardContent>
        </Card>

        {/* tGPA Summary Card */}
        <div className="flex justify-end pt-4">
          <div className="bg-white border border-teal-100 p-6 rounded-2xl shadow-sm flex items-center gap-10 min-w-[300px]">
            <div>
              <p className="text-xs font-bold text-slate-400 uppercase tracking-widest mb-1">
                GPA Hệ 4.0
              </p>
              <p className="text-sm text-teal-600 font-medium">
                {selectedSemester === "all" ? "Toàn khóa học" : `Học kỳ ${selectedSemester}`}
              </p>
            </div>
            <div className="text-5xl font-black text-teal-700">
              {averageGPA}
            </div>
          </div>
        </div>

      </div>
    </div>
  )
}