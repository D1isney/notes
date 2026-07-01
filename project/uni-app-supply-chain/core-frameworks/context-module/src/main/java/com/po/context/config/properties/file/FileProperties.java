package com.po.context.config.properties.file;

import java.util.List;

public class FileProperties {


    private String uploadPath;

    private String loadPath;

    public String getUploadPath() {
        return uploadPath;
    }

    public void setUploadPath(String uploadPath) {
        this.uploadPath = uploadPath;
    }

    public String getLoadPath() {
        return loadPath;
    }

    public void setLoadPath(String loadPath) {
        this.loadPath = loadPath;
    }


    public static class LibreOfficeProperties {
        private boolean enabled;

        private String home;

        private List<String> ports;

        private int maxTasksPreProcess;

        private int taskExecutionTimeout;

        private int taskQueueTimeout;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getHome() {
            return home;
        }

        public void setHome(String home) {
            this.home = home;
        }

        public List<String> getPorts() {
            return ports;
        }

        public void setPorts(List<String> ports) {
            this.ports = ports;
        }

        public int getMaxTasksPreProcess() {
            return maxTasksPreProcess;
        }

        public void setMaxTasksPreProcess(int maxTasksPreProcess) {
            this.maxTasksPreProcess = maxTasksPreProcess;
        }

        public int getTaskExecutionTimeout() {
            return taskExecutionTimeout;
        }

        public void setTaskExecutionTimeout(int taskExecutionTimeout) {
            this.taskExecutionTimeout = taskExecutionTimeout;
        }

        public int getTaskQueueTimeout() {
            return taskQueueTimeout;
        }

        public void setTaskQueueTimeout(int taskQueueTimeout) {
            this.taskQueueTimeout = taskQueueTimeout;
        }
    }





}
