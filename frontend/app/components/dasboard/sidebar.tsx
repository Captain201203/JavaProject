// src/components/Sidebar.tsx (hoặc đường dẫn tương ứng của bạn)
"use client"

import { useEffect, useState, useMemo } from "react"
import Link from "next/link"
import { usePathname } from "next/navigation"
import { cn } from "@/lib/utils"
import { Avatar, AvatarFallback } from "@/components/ui/avatar"
import { Skeleton } from "@/components/ui/skeleton"
import {
  LayoutDashboard, Users, BookOpen, GraduationCap,
  PenTool, Calendar, BookMarked, UserCog, LogOut, ShieldCheck, 
  Shield // ✨ Import thêm icon Shield cho Role
} from "lucide-react"

// Định nghĩa danh sách Menu
const navItems = [
  { title: "Dashboard", href: "/page/dashboard", icon: LayoutDashboard, roles: ["TEACHER", "STUDENT"] },
  { title: "Input Scores", href: "/page/scores/input/semester", icon: PenTool, roles: ["TEACHER"] },
  { title: "Accounts", href: "/page/account", icon: UserCog, roles: [] }, 
  
  // ✨ THÊM MỤC ROLES Ở ĐÂY (Chỉ dành cho ADMIN)
  { title: "Roles Management", href: "/page/roles", icon: Shield, roles: [] }, 
  
  { title: "Students", href: "/page/students", icon: Users, roles: ["TEACHER"] },
  { title: "Classes", href: "/page/classes", icon: BookOpen, roles: ["TEACHER"] },
  { title: "Teachers", href: "/page/teachers", icon: GraduationCap, roles: [] },
  { title: "Majors", href: "/page/majors", icon: BookOpen, roles: [] },
  { title: "Semesters", href: "/page/semesters", icon: Calendar, roles: [] },
  { title: "Subjects", href: "/page/subjects", icon: BookMarked, roles: ["TEACHER"] },
]

export function Sidebar() {
  const pathname = usePathname()
  const [mounted, setMounted] = useState(false)
  const [userData, setUserData] = useState({ role: "", username: "" })

  useEffect(() => {
    setMounted(true)
    // Lấy thông tin từ localStorage (được lưu sau khi login thành công)
    setUserData({
      role: localStorage.getItem("user_role") || "",
      username: localStorage.getItem("user_username") || "User"
    })
  }, [])

  // ✨ LOGIC LỌC THÔNG MINH: 
  const filteredNavItems = useMemo(() => {
    if (!userData.role) return []
    
    // Nếu là ADMIN: Thấy tất cả các mục navItems
    if (userData.role === "ADMIN") return navItems 
    
    // Nếu là role khác (TEACHER/STUDENT): Chỉ thấy các mục có tên role trong mảng roles
    return navItems.filter(item => item.roles.includes(userData.role))
  }, [userData.role])

  const handleLogout = () => {
    localStorage.clear()
    window.location.href = "/page/login"
  }

  // Tránh lỗi Hydration bằng cách không render cho đến khi mounted
  if (!mounted) return <div className="w-64 border-r h-screen bg-background animate-pulse" />

  return (
    <aside className="flex h-screen w-64 flex-col border-r bg-white shadow-sm overflow-hidden sticky top-0">
      {/* Logo Section */}
      <div className="px-6 py-8">
        <div className="flex items-center gap-3">
          <div className="bg-teal-600 p-2 rounded-xl shadow-lg shadow-teal-100">
            <BookMarked className="text-white w-6 h-6" />
          </div>
          <div className="flex flex-col">
            <span className="text-xl font-bold tracking-tight text-slate-800 leading-none">EduManage</span>
            <span className="text-[10px] text-teal-600 font-bold uppercase tracking-wider mt-1">Hệ thống quản lý</span>
          </div>
        </div>
      </div>

      {/* Navigation Section */}
      <nav className="flex-1 px-4 space-y-1 overflow-y-auto scrollbar-hide py-2">
        {filteredNavItems.length > 0 ? (
          filteredNavItems.map((item) => {
            const isActive = pathname.startsWith(item.href)

            return (
              <Link
                key={item.href}
                href={item.href}
                className={cn(
                  "group flex items-center gap-3 rounded-xl px-4 py-3 text-sm font-medium transition-all duration-200",
                  isActive
                    ? "bg-teal-600 text-white shadow-md shadow-teal-200 translate-x-1"
                    : "text-slate-500 hover:bg-teal-50 hover:text-teal-700"
                )}
              >
                <item.icon className={cn("h-5 w-5", isActive ? "text-white" : "group-hover:scale-110 transition-transform")} />
                {item.title}
              </Link>
            )
          })
        ) : (
          <div className="space-y-3 px-2">
            <Skeleton className="h-10 w-full rounded-xl" />
            <Skeleton className="h-10 w-full rounded-xl" />
            <Skeleton className="h-10 w-full rounded-xl" />
          </div>
        )}
      </nav>

      {/* User Info Section */}
      <div className="p-4 mt-auto border-t bg-slate-50/50">
        <div className="flex items-center gap-3 p-3 rounded-2xl bg-white border border-slate-100 shadow-sm mb-3">
          <Avatar className="h-10 w-10 border-2 border-teal-50">
            <AvatarFallback className="bg-teal-600 text-white text-xs font-bold uppercase">
              {userData.username.substring(0, 2)}
            </AvatarFallback>
          </Avatar>
          <div className="flex-1 min-w-0">
            <p className="text-xs font-bold text-slate-800 truncate">
               {userData.username}
            </p>
            <div className="flex items-center gap-1">
               <ShieldCheck className="w-3 h-3 text-teal-600" />
               <p className="text-[9px] font-black text-teal-600 uppercase tracking-tighter">
                {userData.role}
               </p>
            </div>
          </div>
        </div>

        <button 
          onClick={handleLogout}
          className="w-full flex items-center justify-center gap-2 py-2.5 text-xs font-bold text-red-500 hover:bg-red-50 rounded-xl transition-colors"
        >
          <LogOut className="w-4 h-4" />
          Đăng xuất
        </button>
      </div>
    </aside>
  )
}