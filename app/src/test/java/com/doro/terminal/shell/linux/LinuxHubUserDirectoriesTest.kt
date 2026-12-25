package com.doro.terminal.shell.linux

import com.doro.terminal.shell.GuestLocale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LinuxHubUserDirectoriesTest {
    @Test
    fun exposesEveryStandardXdgDirectory() {
        assertEquals(
            listOf(
                "Desktop",
                "Documents",
                "Downloads",
                "Music",
                "Pictures",
                "Public",
                "Templates",
                "Videos",
            ),
            LinuxHubUserDirectories.directories,
        )
    }

    @Test
    fun rendersDesktopPathUsedByNautilus() {
        val content = LinuxHubUserDirectories.userDirsFile()
        assertTrue(content.contains("XDG_DESKTOP_DIR=\"\$HOME/Desktop\""))
        assertTrue(content.contains("XDG_DOCUMENTS_DIR=\"\$HOME/Documents\""))
        assertTrue(content.contains("\n"))
        assertFalse(content.contains("\\n"))
        assertEquals("zh_CN", GuestLocale.ZH.xdgLocale)
    }

    @Test
    fun bookmarksPointAtExistingLocalizedDirectories() {
        val content = LinuxHubUserDirectories.bookmarksFile("qwer", GuestLocale.ZH)
        assertTrue(content.contains("file:///home/qwer/Desktop 桌面"))
        assertTrue(content.contains("file:///home/qwer/Documents 文档"))
        assertTrue(content.contains("file:///home/qwer/Downloads 下载"))
        assertFalse(content.contains("\\n"))
    }

    @Test
    fun bookmarksUseSelectedGuestLocale() {
        val en = LinuxHubUserDirectories.bookmarksFile("qwer", GuestLocale.EN)
        assertTrue(en.contains("file:///home/qwer/Desktop Desktop"))
        val ru = LinuxHubUserDirectories.bookmarksFile("qwer", GuestLocale.RU)
        assertTrue(ru.contains("file:///home/qwer/Desktop Рабочий стол"))
        assertTrue(ru.contains("file:///home/qwer/Downloads Загрузки"))
    }
}
