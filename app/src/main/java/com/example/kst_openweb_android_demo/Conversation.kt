package com.example.kst_openweb_android_demo

import androidx.fragment.app.Fragment
import spotIm.common.api.callbacks.OWFlowActionCallbackType
import spotIm.common.api.callbacks.OWFlowActionsCallbacks
import spotIm.common.api.callbacks.SpotCallback
import spotIm.common.api.helpers.OWPostId
import spotIm.common.api.model.Article
import spotIm.common.api.model.OWFlowSourceType
import spotIm.common.api.model.settings.OWAdditionalSettings
import spotIm.common.api.model.settings.article.OWArticleInformationStrategy
import spotIm.common.api.model.settings.article.OWArticleSettings
import spotIm.common.api.model.settings.conversation.OWConversationSettings
import spotIm.common.api.model.settings.conversation.style.OWConversationStyle
import spotIm.sdk.OpenWeb

fun getConversationFragment(callback: SpotCallback<Fragment>) {
    val customConversationStyle = OWConversationStyle.Compact

    val additionalSettings = OWAdditionalSettings(
        conversationSettings = OWConversationSettings(conversationStyle = customConversationStyle)
    )

    val articleSettings =
        OWArticleSettings(
            articleInformationStrategy =
            OWArticleInformationStrategy.Local(
                Article(
                    url = "https://example.com/article",
                    title = "Sample Article",
                    subtitle = "An example article"
                )
            )
        )

    OpenWeb.manager.ui.flows.fragments.getConversation(
        postId = "sdk1", // Replace with your actual post ID
        articleSettings = articleSettings,
        additionalSettings = additionalSettings,
        flowActionsCallback =
        object : OWFlowActionsCallbacks {
            override fun callback(
                type: OWFlowActionCallbackType,
                source: OWFlowSourceType,
                postId: OWPostId
            ) {
                // Handle flow-specific actions
                // You can add custom logic here based on the callback type and
                // source
            }
        },
        callback = callback
    )
}
