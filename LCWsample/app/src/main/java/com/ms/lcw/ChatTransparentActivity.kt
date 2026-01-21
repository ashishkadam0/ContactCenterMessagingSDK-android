package com.ms.lcw
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.lcw.lsdk.chat.LiveChatMessaging
import com.lcw.lsdk.chat.Responses.GetMessageResponse
import com.lcw.lsdk.components.LiveChatMessagingFragment
import com.lcw.lsdk.data.model.ErrorResponse
import com.lcw.lsdk.data.requests.ChatSDKMessage
import com.lcw.lsdk.listeners.LCWMessagingDelegate
import kotlin.apply

class ChatTransparentActivity : AppCompatActivity(), LiveChatMessagingFragment.LCWMessagingFragmentActionListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_bottomsheet)

        val sheet = findViewById<View>(R.id.bottomSheetContainer)
        val dimView = findViewById<View>(R.id.dimView)
        val btnClose = findViewById<View>(R.id.btnClose)

        // Set sheet height to 70%
        val screenHeight = resources.displayMetrics.heightPixels
        sheet.layoutParams = sheet.layoutParams.apply {
            height = (screenHeight * 0.7f).toInt()
        }

        // Always load a fresh chat fragment
        if (savedInstanceState == null) {
            val sdk = LiveChatMessaging.getInstance()

            val chatFragment = sdk.getBrandedMessagingFragment(
                this,
                sdk.omniChannelConfig,
                sdk.chatSDKConfig,
                null
            )

            supportFragmentManager.beginTransaction()
                .replace(R.id.chatContainer, chatFragment, "ChatFragment")
                .commit()
            btnClose.setOnClickListener {
                chatFragment.onClose()
            }

            // minimize actions
            dimView.setOnClickListener {
                chatFragment.onMinimize()
                finish()
            }
        }

        setupDelegates()

    }

    private fun setupDelegates() {
        LiveChatMessaging.getInstance().lcwMessagingDelegate = object : LCWMessagingDelegate {

            override fun onChatMinimizeButtonClick() {
            }

            override fun onChatCloseButtonClicked() {
            }

            override fun onViewDisplayed() {
            }

            override fun onChatInitiated() {
            }

            override fun onCustomerChatEnded() {
            }

            override fun onAgentChatEnded() {
            }

            override fun onAgentAssigned(content: String) {
            }

            override fun onLinkClicked(link: String) {
            }

            override fun onNewCustomerMessage(message: ChatSDKMessage) {
            }

            override fun onNewMessageReceived(message: GetMessageResponse?) {
            }

            override fun onError(error: ErrorResponse?) {
            }

            override fun onPreChatSurveyDisplayed() {
            }

            override fun onPostChatSurveyDisplayed() {
            }

            override fun onChatRestored() {
            }
        }
    }

    override fun onFinish() {
        overridePendingTransition(0, R.anim.slide_down)
        finish()
    }

    override fun refreshMenu() {

    }
}
