package itera.features.profile.commands

import java.util.UUID
import itera.features.profile.domain.Skill

final case class InitializeProfileCommand(
  userId: UUID,
  names: String,
  surnames: String,
  institutionId: Option[UUID] = None,
  cycle: Option[Int] = None,
  skills: Option[List[Skill]] = None
)

final case class UpdateProfileCommand(
  userId: UUID,
  names: Option[String],
  surnames: Option[String],
  institutionId: Option[UUID],
  cycle: Option[Int],
  skills: Option[List[Skill]],
  photo: Option[String],
  academicGoal: Option[String],
  experience: Option[Int]
)
