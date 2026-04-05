// src/app/page/account/roles/page.tsx
"use client"

import React, { useEffect, useState } from "react"
import { roleService } from "@/app/service/role/service"
import { IRole } from "@/app/types/role/type"
import { ShieldCheck, Plus, Trash2, Edit2, Loader2, Info } from "lucide-react"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"

export default function RoleManagementPage() {
  const [roles, setRoles] = useState<IRole[]>([])
  const [loading, setLoading] = useState(true)
  const [isSubmitting, setIsSubmitting] = useState(false)

  const [formData, setFormData] = useState<IRole>({
    roleName: "",
    roleType: "",
    description: ""
  })

  const fetchRoles = async () => {
    try {
      setLoading(true)
      const data = await roleService.getAll()
      setRoles(data)
    } catch (error) {
      console.error("Lỗi lấy danh sách Role:", error)
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { fetchRoles() }, [])

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    try {
      setIsSubmitting(true)
      await roleService.createRole(formData)
      alert("Tạo vai trò thành công!")
      setFormData({ roleName: "", roleType: "", description: "" })
      fetchRoles()
    } catch (error) {
      alert("Lỗi khi tạo Role")
    } finally {
      setIsSubmitting(false)
    }
  }

  const handleDelete = async (id: string) => {
    if (!confirm("Xóa vai trò này có thể gây lỗi cho các tài khoản đang sử dụng. Tiếp tục?")) return
    try {
      await roleService.deleteRole(id)
      fetchRoles()
    } catch (error) {
      alert("Không thể xóa vai trò này")
    }
  }

  return (
    <div className="p-8 max-w-6xl mx-auto space-y-8">
      <div className="flex items-center justify-between">
        <h1 className="text-3xl font-bold flex items-center gap-2 text-slate-800">
          <ShieldCheck className="text-teal-600 w-8 h-8" /> Quản lý Vai trò (Roles)
        </h1>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Form Thêm Role */}
        <Card className="lg:col-span-1 shadow-md border-teal-50">
          <CardHeader>
            <CardTitle className="text-lg text-teal-700">Thêm vai trò mới</CardTitle>
          </CardHeader>
          <CardContent>
            <form onSubmit={handleSubmit} className="space-y-4">
              <div className="space-y-2">
                <Label>Tên vai trò (Hiển thị)</Label>
                <Input 
                  placeholder="Ví dụ: Giảng viên" 
                  value={formData.roleName}
                  onChange={e => setFormData({...formData, roleName: e.target.value})}
                  required 
                />
              </div>
              <div className="space-y-2">
                <Label>Mã định danh (Role Type)</Label>
                <Input 
                  placeholder="Ví dụ: TEACHER" 
                  value={formData.roleType}
                  onChange={e => setFormData({...formData, roleType: e.target.value.toUpperCase()})}
                  required 
                />
                <p className="text-[10px] text-slate-400 italic">* Viết hoa, dùng để phân quyền trong Code</p>
              </div>
              <div className="space-y-2">
                <Label>Mô tả</Label>
                <Input 
                  value={formData.description}
                  onChange={e => setFormData({...formData, description: e.target.value})}
                />
              </div>
              <Button className="w-full bg-teal-600 hover:bg-teal-700" disabled={isSubmitting}>
                {isSubmitting ? <Loader2 className="animate-spin w-4 h-4 mr-2" /> : <Plus className="w-4 h-4 mr-2" />}
                Lưu vai trò
              </Button>
            </form>
          </CardContent>
        </Card>

        {/* Danh sách Role */}
        <Card className="lg:col-span-2 shadow-md">
          <CardContent className="p-0">
            <table className="w-full text-sm text-left">
              <thead className="bg-slate-50 text-slate-600 font-bold border-b">
                <tr>
                  <th className="px-6 py-4">Tên vai trò</th>
                  <th className="px-6 py-4">Mã (Type)</th>
                  <th className="px-6 py-4">Hành động</th>
                </tr>
              </thead>
              <tbody>
                {loading ? (
                  <tr><td colSpan={3} className="text-center py-10"><Loader2 className="animate-spin inline text-teal-600" /></td></tr>
                ) : roles.map((role) => (
                  <tr key={role.roleId} className="border-b hover:bg-slate-50 transition-colors">
                    <td className="px-6 py-4 font-medium text-slate-800">{role.roleName}</td>
                    <td className="px-6 py-4">
                      <span className="bg-teal-100 text-teal-700 px-2 py-1 rounded text-xs font-bold uppercase">
                        {role.roleType}
                      </span>
                    </td>
                    <td className="px-6 py-4 flex gap-2">
                      <Button variant="ghost" size="icon" className="text-red-500" onClick={() => handleDelete(role.roleId!)}>
                        <Trash2 className="w-4 h-4" />
                      </Button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </CardContent>
        </Card>
      </div>
    </div>
  )
}