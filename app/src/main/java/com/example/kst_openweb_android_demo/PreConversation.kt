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
import spotIm.common.api.model.settings.preconversation.OWPreConversationSettings
import spotIm.common.api.model.settings.preconversation.style.OWPreConversationStyle
import spotIm.sdk.OpenWeb

fun getPreConversationFragment(callback: SpotCallback<Fragment>) {

    val customPreConversationStyle = OWPreConversationStyle.Custom(numberOfComments = 5)

    val additionalSettings = OWAdditionalSettings(
        preConversationSettings = OWPreConversationSettings(preConversationStyle = customPreConversationStyle)
//      preConversationSettings = OWPreConversationSettings(preConversationStyle = OWPreConversationStyle.Compact)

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
    OpenWeb.manager.ui.flows.fragments.getPreConversation(
        postId = "sdk1",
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
            }
        },
        callback = callback
    )
}
