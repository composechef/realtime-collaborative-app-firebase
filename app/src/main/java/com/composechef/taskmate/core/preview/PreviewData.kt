package com.composechef.taskmate.core.preview

import com.composechef.taskmate.core.model.DueDate
import com.composechef.taskmate.core.model.ListInvite
import com.composechef.taskmate.core.model.Member
import com.composechef.taskmate.core.model.SharedList
import com.composechef.taskmate.core.model.Task
import com.composechef.taskmate.core.model.User

/** Sample data used only by the Compose previews. */
internal object PreviewData {
    val alex = Member(id = "alex", name = "Alex Morgan", initials = "AM")
    val sam = Member(id = "sam", name = "Sam Kalala", initials = "SK")
    val jules = Member(id = "jules", name = "Jules Lambert", initials = "JL")

    val user = User(id = alex.id, name = alex.name, email = "alex@example.com")

    val launch = SharedList(
        id = "launch",
        name = "Studio launch",
        description = "Get ready for the studio launch.",
        color = 0,
        code = "STUDIO",
        ownerId = alex.id,
        members = listOf(alex, sam, jules),
    )

    val home = SharedList(
        id = "home",
        name = "Home",
        description = "Organize projects around the house.",
        color = 1,
        code = "HOMELY",
        ownerId = sam.id,
        members = listOf(alex, sam),
    )

    val weekend = SharedList(
        id = "weekend",
        name = "Weekend",
        description = "Plan our next outings.",
        color = 2,
        code = "WKND26",
        ownerId = alex.id,
        members = listOf(alex, sam, jules),
    )

    val lists = listOf(launch, home, weekend)

    val tasks = listOf(
        Task(
            id = "moodboard",
            listId = launch.id,
            title = "Create the mood board",
            assigneeId = alex.id,
            due = DueDate.Today,
        ),
        Task(
            id = "logo",
            listId = launch.id,
            title = "Sketch some logo ideas",
            assigneeId = sam.id,
            due = DueDate.Tomorrow,
        ),
        Task(
            id = "venue",
            listId = launch.id,
            title = "Book the venue",
            assigneeId = alex.id,
            due = DueDate.ThisWeek,
            completed = true,
        ),
        Task(
            id = "tap",
            listId = home.id,
            title = "Fix the kitchen tap",
            assigneeId = alex.id,
            due = DueDate.ThisWeek,
        ),
        Task(id = "restaurant", listId = weekend.id, title = "Pick the restaurant"),
    )

    val invite = ListInvite(code = "TOGETH", listId = "garden", name = "Community garden", color = 3)
}
