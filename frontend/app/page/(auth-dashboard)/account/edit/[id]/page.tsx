// src/app/page/account/edit/[id]/page.tsx
"use client"

import { useEffect, useState } from "react"
import { useRouter, useParams } from "next/navigation"
import { accountService } from "@/app/service/account/service"
import { roleService } from "@/app/service/role/service"
import { IRole } from "@/app/types/role/type"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Input } from "@/components/ui/input"
import { Button } from "@/components/ui/button"
import { Label } from "@/components/ui/label"

export default function EditAccountPage() {
  const params = useParams()
  const accountId = params.id as string
  const router = useRouter()
  
  const [roles, setRoles] = useState<IRole[]>([])
  const [formData, setFormData] = useState({
    username: "",
    roleId: ""
  })

  useEffect(() => {
    const initData = async () => {
      const [acc, roleList] = await Promise.all([
        accountService.getById(accountId),
        roleService.getAll()
      ])
      setRoles(roleList)
      setFormData({ username: acc.username, roleId: acc.roleId })
    }
    initData()
  }, [accountId])

  const handleUpdate = async (e: React.FormEvent) => {
    e.preventDefault()
    try {
      await accountService.update(accountId, formData)
      router.push("/page/account")
    } catch (err) {
      alert("Cập nhật thất bại")
    }
  }

  return (
    <div className="p-10 flex justify-center bg-slate-50 min-h-screen">
      <Card className="w-full max-w-lg shadow-lg">
        <CardHeader className="bg-slate-50 border-b">
            <CardTitle className="text-slate-800">Cập nhật tài khoản</CardTitle>
            <p className="text-xs text-slate-500 font-mono">ID: {accountId}</p>
        </CardHeader>
        <CardContent className="pt-6">
          <form onSubmit={handleUpdate} className="space-y-4">
            <div className="space-y-2">
              <Label className="font-semibold">Username</Label>
              <Input value={formData.username} onChange={e => setFormData({...formData, username: e.target.value})} />
            </div>
            
            <div className="space-y-2">
              <Label className="font-semibold">Thay đổi quyền hạn</Label>
              <select 
                className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm focus:ring-2 focus:ring-blue-500"
                value={formData.roleId}
                onChange={e => setFormData({...formData, roleId: e.target.value})}
              >
                {roles.map(r => (
                  <option key={r.roleId} value={r.roleId}>{r.roleName}</option>
                ))}
              </select>
            </div>
            
            <div className="flex gap-3 pt-4">
                <Button type="button" variant="outline" className="flex-1" onClick={() => router.back()}>Hủy</Button>
                <Button type="submit" className="flex-1 bg-blue-600 hover:bg-blue-700 text-white">Cập nhật</Button>
            </div>
          </form>
        </CardContent>
      </Card>
    </div>
  )
}