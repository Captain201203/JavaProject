"use client"

import { useEffect, useState, useMemo } from "react"
import Link from "next/link"
import { usePathname } from "next/navigation"
import { cn } from "@/lib/utils"
import { Avatar, AvatarFallback } from "@/components/ui/avatar"
import { Skeleton } from "@/components/ui/skeleton"
import {
  LayoutDashboard, Users, BookOpen, GraduationCap,
  PenTool, Calendar, BookMarked, UserCog, LogOut, ShieldCheck
} from "lucide-react"

// Định nghĩa danh sách Menu
const navItems = [
  { title: "Dashboard", href: "/page/dashboard", icon: LayoutDashboard, roles: ["TEACHER", "STUDENT"] },
  { title: "Input Scores", href: "/page/scores", icon: PenTool, roles: ["TEACHER"] },
  { title: "Accounts", href: "/page/account", icon: UserCog, roles: [] }, // Chỉ Admin thấy (mảng trống vì logic Admin auto-pass)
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
    setUserData({
      role: localStorage.getItem("user_role") || "",
      username: localStorage.getItem("user_username") || "User"
    })
  }, [])

  // ✨ LOGIC LỌC THÔNG MINH: Admin thấy tất cả, các role khác lọc theo mảng roles
  const filteredNavItems = useMemo(() => {
    if (!userData.role) return []
    if (userData.role === "ADMIN") return navItems // Admin thấy hết
    return navItems.filter(item => item.roles.includes(userData.role))
  }, [userData.role])

  const handleLogout = () => {
    localStorage.clear()
    window.location.href = "/page/login"
  }

  if (!mounted) return <div className="w-64 border-r h-screen bg-background animate-pulse" />

  return (
    <aside className="flex h-screen w-64 flex-col border-r bg-white shadow-sm overflow-hidden">
      {/* Logo Section */}
      <div className="px-6 py-8">
        <div className="flex items-center gap-3">
          <div className="bg-teal-600 p-2 rounded-xl shadow-lg shadow-teal-200">
            <BookMarked className="text-white w-6 h-6" />
          </div>
          <div className="flex flex-col">
            <span className="text-xl font-bold tracking-tight text-slate-800 leading-none">EduManage</span>
            <span className="text-[10px] text-teal-600 font-bold uppercase tracking-tighter mt-1">Hệ thống quản lý</span>
          </div>
        </div>
      </div>

      {/* Navigation Section */}
      <nav className="flex-1 px-4 space-y-1 overflow-y-auto scrollbar-hide py-2">
        {filteredNavItems.length > 0 ? (
          filteredNavItems.map((item) => {
            const isActive = item.href === "/page/dashboard" 
              ? pathname === item.href 
              : pathname.startsWith(item.href)

            return (
              <Link
                key={item.href}
                href={item.href}
                className={cn(
                  "group flex items-center gap-3 rounded-xl px-4 py-3 text-sm font-medium transition-all duration-200",
                  isActive
                    ? "bg-teal-600 text-white shadow-lg shadow-teal-200 translate-x-1"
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

      {/* User Info & Logout Section */}
      <div className="p-4 mt-auto border-t bg-slate-50/80">
        <div className="flex items-center gap-3 p-3 rounded-2xl bg-white border border-slate-100 shadow-sm mb-3">
          <Avatar className="h-10 w-10 border-2 border-teal-100 ring-2 ring-white">
            <AvatarFallback className="bg-teal-600 text-white text-xs font-bold uppercase">
              {userData.username.substring(0, 2)}
            </AvatarFallback>
          </Avatar>
          <div className="flex-1 min-w-0">
            <p className="text-xs font-bold text-slate-800 truncate mb-0.5">
               {userData.username.split('@')[0]}
            </p>
            <div className="flex items-center gap-1">
               <ShieldCheck className="w-3 h-3 text-teal-600" />
               <p className="text-[9px] font-extrabold text-teal-600 uppercase tracking-widest">{userData.role}</p>
            </div>
          </div>
        </div>

        <button 
          onClick={handleLogout}
          className="w-full flex items-center justify-center gap-2 py-2.5 text-xs font-bold text-red-500 hover:bg-red-50 rounded-xl transition-colors border border-transparent hover:border-red-100"
        >
          <LogOut className="w-4 h-4" />
          Đăng xuất
        </button>
      </div>
    </aside>
  )
}