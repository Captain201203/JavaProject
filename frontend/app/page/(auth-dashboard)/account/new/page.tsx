// src/app/page/account/new/page.tsx
"use client"

import { useEffect, useState } from "react"
import { useRouter } from "next/navigation"
import { accountService } from "@/app/service/account/service"
import { roleService } from "@/app/service/role/service"
import { IRole } from "@/app/types/role/type"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Input } from "@/components/ui/input"
import { Button } from "@/components/ui/button"
import { Label } from "@/components/ui/label"
import { Plus, Loader2, ArrowLeft } from "lucide-react"


export default function NewAccountPage() {
  const [roles, setRoles] = useState<IRole[]>([])
  const [formData, setFormData] = useState({
      username: "",
      password: "",
      email: "",    // ✨ Phải thêm trường này
      roleId: "",
      role: "USER", // ✨ Thêm giá trị tạm hoặc để trống tùy Interface
      accountId: ""
  });
  const router = useRouter()

  useEffect(() => {
    const fetchRoles = async () => {
      const data = await roleService.getAll()
      setRoles(data)
      if (data.length > 0) setFormData(prev => ({ ...prev, roleId: data[0].roleId! }))
    }
    fetchRoles()
  }, [])

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    try {
      await accountService.create(formData)
      router.push("/page/account")
    } catch (err) {
      alert("Lỗi: Username hoặc Mã định danh đã tồn tại!")
    }
  }

  return (
    <div className="p-10 flex justify-center bg-slate-50 min-h-screen">
      <Card className="w-full max-w-lg shadow-xl border-t-4 border-t-teal-600">
        <CardHeader>
          <CardTitle className="text-teal-700 flex items-center gap-2">
            <Plus className="w-5 h-5" /> TẠO TÀI KHOẢN MỚI
          </CardTitle>
        </CardHeader>
        <CardContent>
          <form onSubmit={handleSubmit} className="space-y-5">
            <div className="space-y-2">
              <Label className="font-bold">Tên đăng nhập (Username)</Label>
              <Input required value={formData.username} onChange={e => setFormData({...formData, username: e.target.value})} />
            </div>
            
            <div className="space-y-2">
              <Label className="font-bold">Mật khẩu ban đầu</Label>
              <Input type="password" required value={formData.password} onChange={e => setFormData({...formData, password: e.target.value})} />
            </div>

            <div className="space-y-2">
              <Label className="font-bold">Mã định danh (MSSV/GV ID)</Label>
              <Input required value={formData.accountId} placeholder="Ví dụ: 2280600161" onChange={e => setFormData({...formData, accountId: e.target.value})} />
            </div>

            <div className="space-y-2">
              <Label className="font-bold">Phân quyền (Role)</Label>
              <select 
                className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm ring-offset-background focus:outline-none focus:ring-2 focus:ring-teal-500"
                value={formData.roleId}
                onChange={e => setFormData({...formData, roleId: e.target.value})}
              >
                {roles.map(r => (
                  <option key={r.roleId} value={r.roleId}>{r.roleName} ({r.roleType})</option>
                ))}
              </select>
            </div>

            <div className="flex gap-4 pt-4">
               <Button type="button" variant="ghost" className="w-1/2" onClick={() => router.back()}>
                 <ArrowLeft className="w-4 h-4 mr-2" /> Quay lại
               </Button>
               <Button type="submit" className="w-1/2 bg-teal-600 hover:bg-teal-700">Lưu tài khoản</Button>
            </div>
          </form>
        </CardContent>
      </Card>
    </div>
  )
}