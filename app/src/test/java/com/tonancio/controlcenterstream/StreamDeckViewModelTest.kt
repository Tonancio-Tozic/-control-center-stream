package com.tonancio.controlcenterstream.ui.theme

import androidx.compose.ui.graphics.Color
import com.tonancio.controlcenterstream.MainDispatcherRule
import com.tonancio.controlcenterstream.data.network.StreamDeckNetworkClient
import com.tonancio.controlcenterstream.data.preferences.UserPreferencesRepository
import com.tonancio.controlcenterstream.models.ApiResponse
import com.tonancio.controlcenterstream.models.ButtonCategory
import com.tonancio.controlcenterstream.models.DeckButtonConfig
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class StreamDeckViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository: UserPreferencesRepository = mockk(relaxed = true)
    private val networkClient: StreamDeckNetworkClient = mockk(relaxed = true)

    private lateinit var viewModel: StreamDeckViewModel

    @Before
    fun setUp() {
        coEvery { repository.serverIp } returns flowOf("192.168.1.10:5000")
        coEvery { networkClient.getRequest("192.168.1.10:5000", "/player") } returns ApiResponse(
            ok = true,
            title = "Test Song",
            state = "playing",
            volume = 50,
            queueLength = 2
        )

        viewModel = StreamDeckViewModel(repository, networkClient)
        viewModel.stopNowPlayingPolling()
    }

    @Test
    fun `when button is pressed, lastAction updates with network response`() = runTest {
        val mockButton = DeckButtonConfig(1, "Clear Chat", "/clearchat", ButtonCategory.TWITCH, Color.Magenta)
        coEvery { networkClient.getRequest("192.168.1.10:5000", "/clearchat") } returns ApiResponse(ok = true, message = "Chat limpiado 🧹")

        viewModel.onButtonPressed(mockButton)
        testScheduler.runCurrent()

        assertEquals("Chat limpiado 🧹", viewModel.lastAction.value)
    }

    @Test
    fun `when volume is changed, nowPlaying volume updates and sends request`() = runTest {
        coEvery { networkClient.getRequest("192.168.1.10:5000", "/volume?level=80") } returns ApiResponse(ok = true, message = "Volumen: 80%")

        viewModel.onVolumeChanged(80)
        testScheduler.runCurrent()

        assertEquals(80, viewModel.nowPlaying.value.volume)
        coVerify { networkClient.getRequest("192.168.1.10:5000", "/volume?level=80") }
    }

    @Test
    fun `when IP is changed, repository saves new IP`() = runTest {
        // 1. ACTUAR (Ejecutamos la acción en el ViewModel)
        viewModel.onIpChanged("10.0.0.5:5000")
        testScheduler.runCurrent()

        // 2. VERIFICAR EL ESTADO (El valor en memoria cambió)
        assertEquals("10.0.0.5:5000", viewModel.serverIp.value)

        // 3. VERIFICAR LA ACCIÓN (El repositorio fue llamado)
        coVerify { repository.saveServerIp("10.0.0.5:5000") }
    }
}