'use strict';

/* Controllers */

angular.module('app').controller('AppCtrl', function($scope, $localStorage, $window,logger, $state, $http, $log, Idle, Keepalive, $modal,ngDialog) {

    // add 'ie' classes to html
    var isIE = !!navigator.userAgent.match(/MSIE/i);
    isIE && angular.element($window.document.body).addClass('ie');
    isSmartDevice($window) && angular.element($window.document.body).addClass('smart');

    $scope.popitup = function(stateName) {
        console.log(stateName);
        var state = $state.get(stateName);
        var newwindow = window.open($("#contextPath").val() + state.url, '_blank');
        if (window.focus) {
            newwindow.focus();
        }
        return false;
    };

    $scope.closeModals = function() {
        console.log("closed");
        if ($scope.warning) {
            $scope.warning.close();
            $scope.warning = null;
        }

        if ($scope.timedout) {
            $scope.timedout.close();
            $scope.timedout = null;
            window.location = "login?l=true&s=true";
        }
    }

    $scope.convNumToFloat = function(num){
        if(num % 1 == 0){
            num = parseFloat(num).toFixed(2);
        }
        return num;
    }

    $scope.$on('IdleStart', function() {

        $scope.closeModals();

        $scope.warning = $modal.open({
            templateUrl : 'warning-dialog.html',
            controller : 'ModalInstanceCtrl',
            windowClass : 'modal-warning',
            backdrop : 'static'
        });

        $scope.warning.result.then(function() {
            $http.get('keepalive').success(function(data) {
                if (data == true) {
                    console.log("Session kept alive");
                } else {
                    $window.location = 'logout';
                }
            }).error(function(data) {
                $window.location = 'logout';
            });
        }, function() {
            $log.info('Modal dismissed at: ' + new Date());
        });
    });

    $scope.$on('IdleTimeout', function() {

        $scope.closeModals();

        $scope.timedout = $modal.open({
            templateUrl : 'timedout-dialog.html',
            controller : 'ModalInstanceCtrl',
            windowClass : 'modal-danger',
            backdrop : 'static'
        });
    });

    var CurrentYear = new Date().getFullYear()
    $scope.showChatDetails = false;

    // config
    $scope.app = {
        name : 'Paragon Dynamics',
        currentYear : CurrentYear,
        settings : {
            themeID : 1,
            bodyStyle : 'custom-color-1 custom-color',
            headerFixed : true,
            asideFixed : true,
            asideFolded : true,
            asideFoldedHover : false,
            asideDock : false,
            container : false
        }
    };

    $scope.subMenuId = '0';
    $scope.showSubMenu = function(id){
        $scope.subMenuId = id;
    };

    $scope.clearLocalStorage = function() {
        localStorage.clear();
        location.reload();
    };

    $scope.settheme = function(themeID) {
        $scope.app.settings.themeID = themeID;
        switch (themeID) {
        case 1:
            $scope.app.settings.bodyStyle = 'custom-color-1 custom-color';
            break;
        case 2:
            $scope.app.settings.bodyStyle = 'custom-color-2 custom-color';
            break;
        case 3:
            $scope.app.settings.bodyStyle = 'custom-color-3 custom-color';
            break;
        case 4:
            $scope.app.settings.bodyStyle = 'custom-color-4 custom-color';
            break;
        case 5:
            $scope.app.settings.bodyStyle = 'custom-color-5 custom-color';
            break;
        default:
            $scope.app.settings.bodyStyle = 'custom-color-1 custom-color';
        }
    };

    $scope.fontSize = 14;
    $scope.fontSizeClass = '';

    /****************Show Object History Modal**************/
    $scope.openObjHistoryModal = function(clnName, mParams, lHeaderName, lHeaderValue) {
        console.log(lHeaderName);
        console.log(lHeaderValue);
        $http({
            url : "/getobjecthistory?clnName=" + clnName,
            method : "POST",
            data : mParams
        }).success(function(data) {
            if (data.success == true) {
                var ObjHistoryModal = $modal.open({
                    templateUrl : 'ObjHistoryModalTmpl',
                    windowClass: 'obj-history-modal',
                    /*backdrop: "static",*/
                    size : 'xl',
                    controller : [ '$scope', '$modalInstance', function($scope, $modalInstance) {
                        $scope.lHeaderName = lHeaderName;
                        $scope.lHeaderValue = lHeaderValue;
                        $scope.lDataObj = data.lMongoLogRecord;
                    } ]
                });
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.helpVideo = function(helpVideoName,headerName) {
        ngDialog.close();
        ngDialog.open({
            template : 'helpVideoTemplate',
            scope : $scope,
            controller : [ '$scope', 'ngDialog', function($scope, ngDialog) {
                $scope.helpVideoPath = 'feederhelpvideos/'+helpVideoName+'.mp4';
                $scope.headerName = headerName;
                $scope.closeHelpDialog = function() {
                    ngDialog.close();
                };
            } ]
        });
    };


    /****************Change FOnt**************/
    $scope.changeFont = function(fontSizeChange) {
        switch (fontSizeChange) {
        case 1:
            $scope.fontSize = $scope.fontSize + 1;
            if ($scope.fontSize < 17) {
                $scope.fontSizeClass = 'fontSize' + $scope.fontSize;
            }
            break;
        case 2:
            $scope.fontSize = $scope.fontSize - 1;
            if ($scope.fontSize >= 12) {
                $scope.fontSizeClass = 'fontSize' + $scope.fontSize;
            }
            break;
        case 3:
            $scope.fontSize = 14;
            $scope.fontSizeClass = '';
            break;
        default:
            $scope.fontSize = 14;
            $scope.fontSizeClass = '';
        }
    };

    // save settings to local storage
    if (angular.isDefined($localStorage.settings)) {
        $scope.app.settings = $localStorage.settings;
    } else {
        $localStorage.settings = $scope.app.settings;
    }

    $scope.$watch('app.settings', function() {
        if ($scope.app.settings.asideDock && $scope.app.settings.asideFixed) {
            // aside dock and fixed must set the header fixed.
            $scope.app.settings.headerFixed = true;
        }
        // save to local storage
        $localStorage.settings = $scope.app.settings;
    }, true);

    function isSmartDevice($window) {
        // Adapted from http://www.detectmobilebrowsers.com
        var ua = $window['navigator']['userAgent'] || $window['navigator']['vendor'] || $window['opera'];
        // Checks for iOs, Android, Blackberry, Opera Mini, and Windows mobile
        // devices
        return (/iPhone|iPod|iPad|Silk|Android|BlackBerry|Opera Mini|IEMobile/).test(ua);
    }

    $scope.redirectToState = function(stateName) {
        $state.go(stateName);
    };

    $scope.yearsListDrop = [];
    var d = new Date();
    var n = d.getFullYear();
    function getYearsListDrop() {
        for (var index = n+3; index >= 2010; index--) {
            $scope.yearsListDrop.push(index);
        }
    }

    getYearsListDrop();
    
});

app.controller('ModalInstanceCtrl', function($scope, $modalInstance) {

    $scope.ok = function() {
        $modalInstance.close();
    };

    $scope.cancel = function() {
        $modalInstance.dismiss('cancel');
    };
});