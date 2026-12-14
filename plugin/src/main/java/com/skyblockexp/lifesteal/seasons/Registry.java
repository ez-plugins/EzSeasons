package com.skyblockexp.lifesteal.seasons;

import com.skyblockexp.lifesteal.seasons.config.MessageService;

public class Registry {

    private SeasonsApiImpl seasonsApi;

    private SeasonManager seasonManager;

    private MessageService messageService;

    private Runnable seasonCheckTask; // cancel action

    public SeasonsApiImpl getSeasonsApi() {
        return seasonsApi;
    }

    public void setSeasonsApi(SeasonsApiImpl seasonsApi) {
        this.seasonsApi = seasonsApi;
    }

    public SeasonManager getSeasonManager() {
        return seasonManager;
    }

    public void setSeasonManager(SeasonManager seasonManager) {
        this.seasonManager = seasonManager;
    }

    public MessageService getMessageService() {
        return messageService;
    }

    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }

    public Runnable getSeasonCheckTask() {
        return seasonCheckTask;
    }

    public void setSeasonCheckTask(Runnable seasonCheckTask) {
        this.seasonCheckTask = seasonCheckTask;
    }
}
