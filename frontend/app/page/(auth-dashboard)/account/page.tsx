// src/app/page/account/page.tsx
"use client"

import { useEffect, useState } from "react"
import { accountService } from "@/app/service/account/service"
import { IAccount } from "@/app/types/account/type"
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table"
import { Button } from "@/components/ui/button"
import { Plus, Pencil, Trash2, Loader2, Shield } from "lucide-react"
import Link from "next/link"

export default function AccountListPage() {
  const [accounts, setAccounts] = useState<IAccount[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => { loadAccounts() }, [])

  const loadAccounts = async () => {
    try {
      const data = await accountService.getAll()
      setAccounts(data)
    } finally {
      setLoading(false)
    }
  }

  const handleDelete = async (id: string) => {
    if (confirm("Xóa tài khoản này sẽ làm mất quyền truy cập của người dùng. Tiếp tục?")) {
      await accountService.delete(id)
      loadAccounts()
    }
  }

  if (loading) return <div className="flex justify-center p-20"><Loader2 className="animate-spin text-teal-600" /></div>

  return (
    <div className="p-6 space-y-6">
      <div className="flex justify-between items-center">
        <div>
          <h1 className="text-2xl font-bold text-slate-800">QUẢN LÝ TÀI KHOẢN</h1>
          <p className="text-sm text-slate-500">Danh sách người dùng và phân quyền hệ thống</p>
        </div>
        <Link href="/page/account/new">
          <Button className="bg-teal-600 hover:bg-teal-700 shadow-md">
            <Plus className="w-4 h-4 mr-2" /> Thêm tài khoản
          </Button>
        </Link>
      </div>

      <div className="border rounded-xl shadow-sm bg-white overflow-hidden">
        <Table>
          <TableHeader className="bg-slate-50/50">
            <TableRow>
              <TableHead className="font-bold">Username</TableHead>
              <TableHead className="font-bold">Vai trò (Role)</TableHead>
              <TableHead className="font-bold">Mã định danh</TableHead>
              <TableHead className="text-right font-bold">Thao tác</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {accounts.map((account) => (
              <TableRow key={account.accountId} className="hover:bg-slate-50/50 transition-colors">
                <TableCell className="font-medium text-teal-700">{account.username}</TableCell>
                <TableCell>
                    <div className="flex items-center gap-2">
                        <Shield className="w-3 h-3 text-teal-500" />
                        <span className="px-2.5 py-0.5 rounded-full text-[10px] font-bold bg-teal-50 text-teal-700 uppercase border border-teal-100">
                         {/* Hiển thị roleType từ object lồng hoặc fallback là roleId */}
                         {account.roleDetails?.roleName || account.roleId || "N/A"}
                        </span>
                    </div>
                </TableCell>
                <TableCell className="text-slate-500 text-xs font-mono">{account.accountId}</TableCell>
                <TableCell className="text-right space-x-2">
                  <Link href={`/page/account/edit/${account.accountId}`}>
                    <Button variant="ghost" size="sm" className="text-blue-600 hover:bg-blue-50">
                      <Pencil className="w-4 h-4" />
                    </Button>
                  </Link>
                  <Button variant="ghost" size="sm" className="text-red-500 hover:bg-red-50" onClick={() => handleDelete(account.accountId)}>
                    <Trash2 className="w-4 h-4" />
                  </Button>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </div>
    </div>
  )
}