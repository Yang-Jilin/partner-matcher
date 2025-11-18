/**
 * 用户类型
 */
type UserType = {
  id: number
  username: string
  userAccount?: string
  gender?: number
  telephone?: string
  email?: string
  invitedCode?: string
  userState: number
  userRole: number
  avatarURL: string
  tags: string[]
  createTime: Data
}
