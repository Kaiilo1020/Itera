package itera.shared.domain

final case class DomainError(message: String, statusCode: Int = 400) {
  def isNotFound: Boolean = statusCode == 404
  def isUnauthorized: Boolean = statusCode == 401
  def isBadRequest: Boolean = statusCode == 400
}
