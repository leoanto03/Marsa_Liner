/*'use strict';*/
app.controller('loadingSummarylistctrl', function($scope, $timeout, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, LoadingSummaryService, ngDialog, LoadingSummaryErrorService) {

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
   // $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.loadingSummarylist = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : '',
        mloName:''
    }
    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];
    $scope.customerList = [];
    $scope.mlomastershortname = [];

   
    
    
    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        debugger;
        $scope.customerList = datas;
    }).error(function(datas) {
        $scope.customerList = [];
    });
    
    
    $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
        });
    };

    $scope.getVesselList();

    $scope.getLoadingSummaryList = function() {
        $scope.getLoadingSummaryListDetails();

    };

    $scope.getLoadingSummaryListDetails = function() {
        var url = 'app/loadingSummary/list?limitCount=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
        $http.get(url).success(function(data) {
            $scope.rowCollectionS = data.listLoadingSummaryDetails;
            $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getLoadingSummaryList();

    LoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList = result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;

        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

    });

    $scope.$watch('loadingSummarylist.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.loadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        } else {
            $scope.voyage = '';
            $scope.loadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue.id);
            $scope.getVoyagePort(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.loadingSummarylist.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });

    $scope.getVoyage = function(vesselCode) {
        LoadingSummaryService.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        LoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;
        });

    }
    $scope.getVessel = function(voyageCode) {
        LoadingSummaryService.vessel(voyageCode).then(function(result) {
            $scope.vessel = result.data[0].id;
        });
    }

    $scope.loadingSummaryMethdCall = function(loadingSummaryValues, methdName) {

        if (loadingSummaryValues.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (loadingSummaryValues.voyage === "") {
            logger.logError("Select Voyage!");
        } else if (loadingSummaryValues.pol === "") {
            logger.logError("Select Pol!");
        } else if (loadingSummaryValues.pol === loadingSummaryValues.pod) {
            logger.logError("Pol and Pod Should Not Be Same!");
        }

        else {
            var vessel = loadingSummaryValues.vessel.id;
            var voyage = loadingSummaryValues.voyage;
            var pol = loadingSummaryValues.pol;
            var pod = loadingSummaryValues.pod;
            var slot =  loadingSummaryValues.slot;
            var stack = loadingSummaryValues.stack;
            var mloName = loadingSummaryValues.mloName;


        
        if(methdName==='unlockView'){
                var url = 'app/loadingSummary/checkIsLoadingApproved?vessel=' + loadingSummaryValues.vessel.text + "&voyage=" + loadingSummaryValues.voyage + "&pol=" + loadingSummaryValues.pol + "&pod=" + loadingSummaryValues.pod + "&mlo=" + loadingSummaryValues.mloName;
                $http.get(url).success(function(data) {
                   if(data===true){
                       logger.logError("Approved Coastal Voyage Loadings are not allowed to Unlock!");
                   }else{
						
            switch (methdName) {

            case 'AddView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AddView',
                    'stack' : stack,
                    'mloName':mloName,
                }));
                break;
            case 'ModifyView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'ModifyView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'DeleteView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'DeleteView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'ApproveView':
                $state.go('app.operations.loading.loadingsummaryApprove', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'ApproveView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'unlockView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'unlockView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlockView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlockView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminModifyView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminModifyView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlock':
                $state.go('app.operations.loading.loadingsummaryAdminDraft', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlock',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlockApprove':
                $state.go('app.operations.loading.loadingsummaryAdminDraft', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlockApprove',
                    'stack' : stack,
                    'mloName' : mloName


                }));
                break;
            case 'FinalView':
                $state.go('app.operations.loading.loadingsummaryfinalview', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'stack' : stack,
                    'mloName' : mloName

                }));
                break;
            case 'correctionAdvice':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'correctionAdvice',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'correctionApprove':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'correctionApprove',
                    'stack' : stack,
                    'mloName' : mloName

                }));
                break;
            case 'adminDelete':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'adview',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
            case 'cA':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'cA',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
            case 'cApproval':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'cApproval',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
            }
                   }
                    
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
        } else {
            switch (methdName) {

            case 'AddView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AddView',
                    'stack' : stack,
                    'mloName':mloName,
                }));
                break;
            case 'ModifyView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'ModifyView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'DeleteView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'DeleteView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'ApproveView':
                $state.go('app.operations.loading.loadingsummaryApprove', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'ApproveView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'unlockView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'unlockView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlockView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlockView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminModifyView':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminModifyView',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlock':
                $state.go('app.operations.loading.loadingsummaryAdminDraft', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlock',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'AdminUnlockApprove':
                $state.go('app.operations.loading.loadingsummaryAdminDraft', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'AdminUnlockApprove',
                    'stack' : stack,
                    'mloName' : mloName


                }));
                break;
            case 'FinalView':
                $state.go('app.operations.loading.loadingsummaryfinalview', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'stack' : stack,
                    'mloName' : mloName

                }));
                break;
            case 'correctionAdvice':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'correctionAdvice',
                    'stack' : stack,
                    'mloName' : mloName
                }));
                break;
            case 'correctionApprove':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : pod,
                    'slot' : slot,
                    'method' : 'correctionApprove',
                    'stack' : stack,
                    'mloName' : mloName

                }));
                break;
            case 'adminDelete':
                $state.go('app.operations.loading.loadingsummaryAdd', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'adview',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
            case 'cA':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'cA',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
            case 'cApproval':
                $state.go('app.operations.loading.loadingsummaryCorrection', ({
                    'voyage' : loadingSummaryValues.voyage,
                    'pol' : loadingSummaryValues.pol,
                    'pod' : loadingSummaryValues.pod,
                    'slot' : loadingSummaryValues.slot,
                    'method' : 'cApproval',
                    'stack' : loadingSummaryValues.stack,
                    'mloName' : loadingSummaryValues.mloName

                }));
                break;
                case 'AddNilView':
                $state.go('app.operations.loading.loadingsummaryNilAdd', ({
                    'vessel' : vessel,
                    'voyage' : voyage,
                    'pol' : pol,
                    'pod' : '',
                    'slot' : slot,
                    'method' : 'AddNilView',
                    'stack' : stack,
                    'mloName':mloName,
                }));
                break;
            }
		}
                
                

        }
    }

    $scope.loadCorrectionApproveDetails = function(loadingSummaryValues) {
        $state.go('app.operations.loading.loadingsummaryCorrection', ({
            'voyage' : loadingSummaryValues.voyage,
            'pol' : loadingSummaryValues.pol,
            'pod' : loadingSummaryValues.pod,
            'slot' : loadingSummaryValues.slot,
            'method' : 'cA',
            'stack' : loadingSummaryValues.stack,
            'mloName' : loadingSummaryValues.mloName

        }));
    };

    $scope.loadAdminApproveDetails = function(loadingSummaryValues) {
        var vessel = loadingSummaryValues.vessel.id;
        var voyage = loadingSummaryValues.voyage;
        var pol = loadingSummaryValues.pol;
        var pod = loadingSummaryValues.pod;
        var slot = loadingSummaryValues.slot;
        var stack = loadingSummaryValues.stack;
        var mloName = loadingSummaryValues.mloName;


        $state.go('app.operations.loading.loadingsummaryApprove', ({
            'vessel' : vessel,
            'voyage' : voyage,
            'pol' : pol,
            'pod' : pod,
            'slot' : slot,
            'method' : 'AdminApproveView',
            'stack' : stack,
            'mloName':mloName
        }));
    };

    $scope.editLoadingSummaryRow = function(loadingSummaryid, voyage, vessel) {

        $state.go('app.operations.loading.loadingsummaryEdit', ({
            'loadingId' : loadingSummaryid,
            'voyage' : voyage,
            'method' : 'editLoadingSummary',
            'vessel' : vessel
        }));
    }

    $scope.singleRowPrint = function(loadingSummaryid) {
        $state.go('app.operations.loading.loadingsummaryfinalview', ({
            'loadingId' : loadingSummaryid
        }));
    }
    /**
     * Delete Row
     */
    $scope.deleteRowLoadingSummary = function(loadingId, bookdtlid, index) {
        ngDialog.openConfirm().then(function() {

            var url = 'app/loadingSummary/delete?loadingId=' + loadingId + '&bookdtlid=' + bookdtlid;
            $http.get(url).success(function(data) {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(data.errors);
                console.log($scope.errorCode);
                if (data.success) {
                    var tableData = $scope.rowCollectionS;
                    $scope.rowCollectionS.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else if (angular.isDefined($scope.errorCode)) {
                    $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                    $scope.openErrorDialog($scope.errorValue);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        });

    };
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    };
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    
    }
    
});

'use strict';
app.controller('loadingSummaryAddctrl', function($scope, toaster, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, LoadingSummaryErrorService, ngDialog) {
    var methodname = $stateParams.method;
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.sailindateNtExist = false;
    $scope.globalLoadingSummary = $stateParams;
    $scope.loadingSummaryAdd = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        countDays : ''
    }
    $scope.loadingSummaryValidate = {
        isAdd : false,
        isModify : false,
        isDelete : false,
        isAddAdmin : false,
        isUnlock : false,
        isAdminModify : false
    }
    $('#validSailingDate').datetimepicker({
        format : 'DD/MM/YYYY hh:mm'
    });
    var loadingSummaryDetails = {};
    var globalRowCollection = [];
    $scope.loadingSummaryViewAddData = [];
    $scope.loadingSummaryAdd.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryAdd.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryAdd.pol = $scope.globalLoadingSummary.pol;

    /**
     * View Add LoadingSummary
     */

    $scope.getViewAddLoadingSummary = function(loadingSummary) {

        var addloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
        }

        $http.post('app/loadingSummary/viewaddLoadingSummary', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                if (result.existSailingDate) {
                    $scope.sailindateNtExist = true;
                } else {
                    $scope.sailindateNtExist = false;
                }
                $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                $scope.loadingSummaryAdd.countDays = result.countDays;
                if (result.addLoadingSummary.length > 0) {
                    $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                    $scope.globalCheck = true;
                    viewAddhandson();
                    $scope.loadingSummaryValidate.isAdd = true;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    /**
     * Load into DB
     */

    $scope.loadSummary = function(loadingSummaryAdd) {
        var count = 0;
        var cnfrm1 = true;
        var cnfrm2 = true;
        var cnfrm = false;
        var message1 = "", message2 = "";
        var oneDay = 24 * 60 * 60 * 1000;
        var currentDate = new Date();
        var sailingDate = loadingSummaryAdd.sailingDate.substring(0, 10);
        var date = sailingDate.split("/");
        sailingDate = new Date(date[2], date[1] - 1, date[0]);

        var diffBtwndates = Math.round(Math.abs((currentDate.getTime() - sailingDate.getTime()) / (oneDay)));

        angular.forEach(loadingSummaryDetails, function(value, key) {
            if (value.defaultcheckBoxId == true) {
                count = count + 1;
            }
        });
        var cnt = 0, cnt1 = 0;
        if (count > 0) {
            for ( var i = 0; i < count; i++) {
                if (loadingSummaryDetails[i].defaultcheckBoxId) {
                    var oog20 = loadingSummaryDetails[i].oog20;
                    var oog40 = loadingSummaryDetails[i].oog40;
                    var slotLoss = Number(loadingSummaryDetails[i].oogslotLoss);
                    var totaloogs = oog20 + oog40;
                    var mlo = loadingSummaryDetails[i].mloName;
                    if (totaloogs > 0 && slotLoss == 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        cnt++;
                        if (message1 == "") {
                            message1 = "Slot loss should be greater than zero for " + mlo;

                        } else {
                            message1 = message1 + "," + mlo;

                        }

                    }
                    if (totaloogs == 0 && slotLoss > 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        if (loadingSummaryDetails[i].special != 'DAMAGED UNIT' && loadingSummaryDetails[i].special != 'REEFER+OOG') {
                        cnt1++;
                        if (message2 == "") {
                            message2 = "No slot loss should be there when there is no OOG loaded for " + mlo;
                        } else {
                            message2 = message2 + "," + mlo;
                        }
                    }
                    }
                }
            }

            if (cnt > 0) {
                var cnfrm1 = confirm(message1 + ". Do you want to proceed with this loadings ? ");
            }
            if (cnt1 > 0) {
                var cnfrm2 = confirm(message2 + ". Do you want to proceed with this loadings ? ");
            }
            if (diffBtwndates > 3) {
                var message = "Sailing Date is lesser than " + diffBtwndates + " days from today. Do you want to proceed with this loadings ?";
                var cnfrm = confirm(message);
            } else {
                var cnfrm = confirm("Do you want to Add the loadings ? Before going to add Please check the Sailing date")
            }

            if (cnfrm && cnfrm1 && cnfrm2) {
                if (!moment(loadingSummaryAdd.sailingDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Sailing Date format should be DD/MM/YYYY hh:mm");
                } else {
                    var jsonData = {
                        'vessel' : loadingSummaryAdd.vessel.id,
                        'voyage' : loadingSummaryAdd.voyage,
                        'pol' : loadingSummaryAdd.pol,
                        'rotationNo' : loadingSummaryAdd.rotationNo,
                        'sailingDate' : loadingSummaryAdd.sailingDate,
                        'listLoadingSummary' : loadingSummaryDetails,
                        'methodName' : 'Add'
                    }
                    $http.post('app/loadingSummary/loadingSummaryLoad', jsonData).success(function(data) {
                        if (data.success) {
                            logger.logSuccess("Loaded Successfully!");
                           
                            // 🔁 AUTO REDIRECT TO APPROVE
                            $state.go('app.operations.loading.loadingsummaryApprove', {
                                vessel: loadingSummaryAdd.vessel,
                                voyage: loadingSummaryAdd.voyage,
                                pol: loadingSummaryAdd.pol,
                                pod: '',
                                sailingDate: loadingSummaryAdd.sailingDate,
                                slot: '',
                                method: 'ApproveView',
                                stack: '',
                                mloName: ''
                            });
                        } else if (data.code === "T") {
                            $scope.openErrorDialogForLoad(data.errors[0]);
                        } else {
                            logger.logError(data.errors[0]);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                }
            }
        } else {
            logger.logError("Please select record to load");
        }
    }

    /**
     * Gloabl Error Dialog Box
     */
    $scope.openErrorDialogForLoad = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentlErrorLoad',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog1 = function() {
        ngDialog.close();
        $scope.reloadData();
    }

    $scope.reloadData = function() {
        $state.reload();
    }

    /**
     * Get View Modify Loading SummaryDetails
     */
    $scope.getViewModifyLoadingSummary = function(loadingSummary) {
        var addModifyloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName':loadingSummary.mloName,
            'methodName' : 'modify'
        }
        $http.post('app/loadingSummary/viewModifyLoadingSummary', addModifyloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {

                if (result.existSailingDate) {
                    $scope.sailindateNtExist = true;
                } else {
                    $scope.sailindateNtExist = false;
                }
                $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                $scope.loadingSummaryAdd.countDays = result.countDays;
                if (result.addLoadingSummary.length > 0) {
                    $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                    viewModifyhandson();
                    $scope.globalCheck = true;
                    $scope.loadingSummaryValidate.isModify = true;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }

            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    /**
     * modify in Db
     */
    $scope.loadModifySummary = function(loadingSummaryAdd) {

        var cnfrm1 = true;
        var cnfrm2 = true;
        var message1 = "", message2 = "";
        var count = 0;
        var oneDay = 24 * 60 * 60 * 1000;
        var currentDate = new Date();
        var sailingDate = loadingSummaryAdd.sailingDate.substring(0, 10);
        var date = sailingDate.split("/");
        sailingDate = new Date(date[2], date[1] - 1, date[0]);

        var diffBtwndates = Math.round(Math.abs((currentDate.getTime() - sailingDate.getTime()) / (oneDay)));

        angular.forEach(loadingSummaryDetails, function(value, key) {
            if (value.defaultcheckBoxId == true) {
                count = count + 1;
            }
        })
        var cnt = 0, cnt1 = 0;
        if (count > 0) {
            for ( var i = 0; i < count; i++) {
                if (loadingSummaryDetails[i].defaultcheckBoxId) {
                    var oog20 = loadingSummaryDetails[i].oog20;
                    var oog40 = loadingSummaryDetails[i].oog40;
                    var slotLoss = Number(loadingSummaryDetails[i].oogslotLoss);
                    var totaloogs = oog20 + oog40;
                    var mlo = loadingSummaryDetails[i].mloName;
                    if (totaloogs > 0 && slotLoss == 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        cnt++;
                        if (message1 == "") {
                            message1 = "Slot loss should be greater than zero for " + mlo;

                        } else {
                            message1 = message1 + "," + mlo;

                        }

                    }
                    if (totaloogs == 0 && slotLoss > 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        if (loadingSummaryDetails[i].special != 'DAMAGED UNIT' & loadingSummaryDetails[i].special != 'REEFER+OOG') {
                        cnt1++;
                        if (message2 == "") {
                            message2 = "No slot loss should be there when there is no OOG loaded for " + mlo;
                        } else {
                            message2 = message2 + "," + mlo;
                        }
                        }
                    }
                }
            }

            if (cnt > 0) {
                var cnfrm1 = confirm(message1 + ". Do you want to proceed with this loadings ? ");
            }
            if (cnt1 > 0) {
                var cnfrm2 = confirm(message2 + ". Do you want to proceed with this loadings ? ");
            }
            if (Number(diffBtwndates) > 3) {
                var cnfrm = confirm("Sailing Date is lesser than " + diffBtwndates + " days from today. Do you want to proceed with this loadings ? ")
            } else {
                var cnfrm = confirm("Do you want to Add the loadings ? Before going to add Please check the Sailing date")
            }

            if (cnfrm && cnfrm1 && cnfrm2) {
                if (!moment(loadingSummaryAdd.sailingDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Sailing Date format should be DD/MM/YYYY hh:mm");
                }else{
                    var jsonData = {
                            'vessel' : loadingSummaryAdd.vessel.id,
                            'voyage' : loadingSummaryAdd.voyage,
                            'pol' : loadingSummaryAdd.pol,
                            'rotationNo' : loadingSummaryAdd.rotationNo,
                            'sailingDate' : loadingSummaryAdd.sailingDate,
                            'listLoadingSummary' : loadingSummaryDetails
                        }
                    $http.post('app/loadingSummary/loadingSummaryModify', jsonData).success(function(data) {
                        if (data.success) {
                            logger.logSuccess("Modified Successfully!");
                            $state.go('app.operations.loading.loadingsummary');
                        } else {
                            logger.logError(data.errors[0]);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                }
            }
        } else {
            logger.logError("Please select record to Update");
        }

    }
    /**
     * Get View Delete LoadingSummary
     */

    $scope.getViewDeleteLoadingSummary = function(loadingSummary, type) {
        var addModifyloadingSummaryData = {};
        addModifyloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
            'methodName' : (type === "D") ? 'D' : 'AD'
        };
        $http.post('app/loadingSummary/viewDeleteLoadingSummary', addModifyloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                if (result.addLoadingSummary.length > 0) {
                    globalRowCollection = result.addLoadingSummary;
                    $scope.rowCollection = result.addLoadingSummary;
                    $scope.sailindateNtExist = false;
                    $scope.loadingSummaryValidate.isDelete = true;
                    $scope.globalCheck = true;
                    $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                    $scope.loadingSummaryAdd.vessel = result.vesselName;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    /**
     * Delete in DB
     */
    $scope.loadDeleteSummary = function(loadingSummaryAdd, listLoadingSummaryData) {

        var delCount = $filter('filter')(globalRowCollection, {
            defaultcheckBoxId : false
        }, true);
        if (delCount.length !== listLoadingSummaryData.length) {
            var jsonData = {
                'vessel' : loadingSummaryAdd.vessel.id,
                'voyage' : loadingSummaryAdd.voyage,
                'pol' : loadingSummaryAdd.pol,
                'rotationNo' : loadingSummaryAdd.rotationNo,
                'sailingDate' : loadingSummaryAdd.sailingDate,
                'listLoadingSummary' : globalRowCollection
            }
            $http.post('app/loadingSummary/loadingSummaryDelete', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Deleted Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else {
            logger.logError("Please select record to Delete");
        }
    };
    /**
     * Get View Add Admin Loading Summary
     */

    $scope.getViewAddAdminLoadingSummary = function(loadingSummary) {

        var addloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
        }
        $http.post('app/loadingSummary/viewaddAdminLoadingSummary', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                if (result.existSailingDate) {
                    $scope.sailindateNtExist = true;
                } else {
                    $scope.sailindateNtExist = false;
                }
                $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                if (result.addLoadingSummary.length > 0) {
                    $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                    viewAddhandson();
                    $scope.globalCheck = true;
                    $scope.loadingSummaryValidate.isAddAdmin = true;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }
    /**
     * Laod Add in Db
     */
    $scope.loadAddAdminSummary = function(loadingSummaryAdd) {
        var count = 0;
        var cnfrm1 = true;
        var cnfrm2 = true;
        var cnfrm = false;
        var message1 = "", message2 = "";
        var oneDay = 24 * 60 * 60 * 1000;
        var currentDate = new Date();
        var sailingDate = loadingSummaryAdd.sailingDate.substring(0, 10);
        var date = sailingDate.split("/");
        sailingDate = new Date(date[2], date[1] - 1, date[0]);

        var diffBtwndates = Math.round(Math.abs((currentDate.getTime() - sailingDate.getTime()) / (oneDay)));

        angular.forEach(loadingSummaryDetails, function(value, key) {
            var str = value.stack;
            value.stack = str.toUpperCase();
            if (value.defaultcheckBoxId == true) {
                count = count + 1;
            }
        })
        var cnt = 0, cnt1 = 0;
        if (count > 0) {
            for ( var i = 0; i < count; i++) {
                if (loadingSummaryDetails[i].defaultcheckBoxId) {
                    var oog20 = loadingSummaryDetails[i].oog20;
                    var oog40 = loadingSummaryDetails[i].oog40;
                    var slotLoss = Number(loadingSummaryDetails[i].oogslotLoss);
                    var totaloogs = oog20 + oog40;
                    var mlo = loadingSummaryDetails[i].mloName;
                    if (totaloogs > 0 && slotLoss == 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        cnt++;
                        if (message1 == "") {
                            message1 = "Slot loss should be greater than zero for " + mlo;

                        } else {
                            message1 = message1 + "," + mlo;

                        }

                    }
                    if (totaloogs == 0 && slotLoss > 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        if (loadingSummaryDetails[i].special != 'DAMAGED UNIT' & loadingSummaryDetails[i].special != 'REEFER+OOG') {
                        cnt1++;
                        if (message2 == "") {
                            message2 = "No slot loss should be there when there is no OOG loaded for " + mlo;
                        } else {
                            message2 = message2 + "," + mlo;
                        }
                    }
                    }
                }
            }

            if (cnt > 0) {
                cnfrm1 = confirm(message1 + ". Do you want to proceed with this loadings ? ");

            }

            if (cnt1 > 0) {
                cnfrm2 = confirm(message2 + ". Do you want to proceed with this loadings ? ");
            }

            if (diffBtwndates > 3) {
                cnfrm = confirm("Sailing Date is lesser than " + diffBtwndates + " days from today. Do you want to proceed with this loadings ? ")
            } else {
                cnfrm = confirm("Do you want to Add the loadings ? Before going to add Please check the Sailing date")
            }
            if (cnfrm && cnfrm1 && cnfrm2) {
                if (!moment(loadingSummaryAdd.sailingDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Sailing Date format should be DD/MM/YYYY hh:mm");
                } else {
                    var jsonData = {
                        'vessel' : loadingSummaryAdd.vessel.id,
                        'voyage' : loadingSummaryAdd.voyage,
                        'pol' : loadingSummaryAdd.pol,
                        'rotationNo' : loadingSummaryAdd.rotationNo,
                        'sailingDate' : loadingSummaryAdd.sailingDate,
                        'listLoadingSummary' : loadingSummaryDetails,
                        'methodName' : 'AdminAdd'
                    }

                    $http.post('app/loadingSummary/loadingSummaryAddAdmin', jsonData).success(function(data) {
                        if (data.success) {
                            logger.logSuccess("Loaded Successfully!");
                            logger.logError(data.errors[0]);
                            $state.go('app.operations.loading.loadingsummary');
                        } else {
                            logger.logError(data.errors[0]);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });

                }
            }

        } else {
            logger.logError("Please select record to load");
        }
    }
    /**
     * Get View Unlock Details
     */

    $scope.getViewUnlockLoadingSummary = function(loadingSummary, id) {

        if (id === 'unlockView') {
            var addloadingSummaryData = {
                'vessel' : loadingSummary.vessel,
                'voyage' : loadingSummary.voyage,
                'pol' : loadingSummary.pol,
                'pod' : loadingSummary.pod,
                'slot' : loadingSummary.slot,
                'stack' : loadingSummary.stack,
                'mloName' : loadingSummary.mloName,
            }

            $http.post('app/loadingSummary/viewUnlockLoadingSummary', addloadingSummaryData).success(function(result) {

                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                if (result.success) {
                    $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                    if (result.addLoadingSummary.length > 0) {
                        globalRowCollection = result.addLoadingSummary;
                        $scope.rowCollectionUnlock = result.addLoadingSummary;
                        $scope.loadingSummaryValidate.isUnlock = true;
                        $scope.sailindateNtExist = false;
                        $scope.globalCheck = true;
                    } else {
                        $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                        $scope.openErrorDialog($scope.errorValue);
                    }
                } else if (angular.isDefined($scope.errorCode)) {
                    $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                    $scope.openErrorDialog($scope.errorValue);
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else if (id === 'AdminUnlockView') {

            var addloadingSummaryData = {
                'vessel' : loadingSummary.vessel,
                'voyage' : loadingSummary.voyage,
                'pol' : loadingSummary.pol,
                'pod' : loadingSummary.pod,
                'slot' : loadingSummary.slot,
                'stack' : loadingSummary.stack,
                'mloName' : loadingSummary.mloName,
            }

            $http.post('app/loadingSummary/viewAdminRemoveLoadingSummary', addloadingSummaryData).success(function(result) {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                console.log($scope.errorCode);
                if (result.success) {
                    $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                    if (result.addLoadingSummary.length > 0) {
                        globalRowCollection = result.addLoadingSummary;
                        $scope.rowCollectionUnlock = result.addLoadingSummary;
                        $scope.loadingSummaryValidate.isUnlock = true;
                        $scope.globalCheck = true;
                        $scope.sailindateNtExist = false;
                    } else {
                        $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                        $scope.openErrorDialog($scope.errorValue);
                    }
                } else if (angular.isDefined($scope.errorCode)) {
                    $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                    $scope.openErrorDialog($scope.errorValue);
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }

    }
    /**
     * Unlock Into Db
     */

    $scope.loadUnlockSummary = function(loadingSummaryAdd, listLoadingSummaryData) {
        var count = 0;
        angular.forEach(globalRowCollection, function(value, key) {
            if (value.defaultcheckBoxId == true) {
                count = count + 1;
            }
        });

        if (count > 0) {
            var jsonData = {
                'vessel' : loadingSummaryAdd.vessel,
                'voyage' : loadingSummaryAdd.voyage,
                'pol' : loadingSummaryAdd.pol,
                'pod' : loadingSummaryAdd.pod,
                'rotationNo' : loadingSummaryAdd.rotationNo,
                'sailingDate' : loadingSummaryAdd.sailingDate,
                'listLoadingSummary' : globalRowCollection
            }
            $http.post('app/loadingSummary/loadingSummaryUnlock', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Unlocked Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else {
            logger.logError("Please select record to Unlock");
        }

    };
    /**
     * Admin Modify Pending to Confirm
     */
    $scope.getViewAdminModifyLoadingSummary = function(loadingSummary) {

        var addModifyloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'methodName' : 'adminModify'
        }
        $http.post('app/loadingSummary/viewAdminModifyLoadingSummary', addModifyloadingSummaryData).success(function(result) {
            if (result) {
                console.log(result);
                $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                viewModifyhandson();
                $scope.loadingSummaryValidate.isAdminModify = true;
            } else {

            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    /**
     * ADimn Modify
     */
    $scope.loadAdminModifySummary = function(loadingSummaryAdd) {
        $scope.loadingSummaryAdd.sailingDate = $('#sailingDate').val();

        var jsonData = {
            'vessel' : loadingSummaryAdd.vessel.id,
            'voyage' : loadingSummaryAdd.voyage,
            'pol' : loadingSummaryAdd.pol,
            'rotationNo' : loadingSummaryAdd.rotationNo,
            'sailingDate' : loadingSummaryAdd.sailingDate,
            'listLoadingSummary' : loadingSummaryDetails
        }

        $http.post('app/loadingSummary/loadingSummaryAdminModify', jsonData).success(function(data) {
            if (data) {
                logger.logSuccess("Admin Modified Successfully!");
                $state.go('app.operations.loading.loadingsummary');
            } else {
                logger.logError("Data Not Modified. Contact Administrator!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }
    /**
     * Method To Call
     */

    $scope.loadingMethdtoCall = function(globalloadingSummarValues, methodNName) {

        switch (methodNName) {
        case 'AddView':
            var viewAddLoadingSummaryHandson;
            $scope.getViewAddLoadingSummary($scope.globalLoadingSummary);
            $('#viewAddLoading').show();
            $('#viewModifyLoading').hide();
            break;
        case 'ModifyView':
            var viewModifyLoadingSummaryHandson;
            $scope.getViewModifyLoadingSummary($scope.globalLoadingSummary);
            $('#viewModifyLoading').show();
            $('#viewAddLoading').hide();
            break;
        case 'DeleteView':
            $scope.getViewDeleteLoadingSummary($scope.globalLoadingSummary, 'D');
            $('#viewModifyLoading').hide();
            $('#viewAddLoading').hide();
            break;
        case 'AdminView':
            var viewAddLoadingSummaryHandson;
            $scope.getViewAddAdminLoadingSummary($scope.globalLoadingSummary);
            $('#viewAddLoading').show();
            $('#viewModifyLoading').hide();
            break;
        case 'unlockView':
            $scope.getViewUnlockLoadingSummary($scope.globalLoadingSummary, 'unlockView');
            $('#viewAddLoading').hide();
            $('#viewModifyLoading').hide();
            break;
        case 'AdminUnlockView':
            $scope.getViewUnlockLoadingSummary($scope.globalLoadingSummary, 'AdminUnlockView');
            $('#viewAddLoading').hide();
            $('#viewModifyLoading').hide();
            break;
        case 'adview':
            $scope.getViewDeleteLoadingSummary($scope.globalLoadingSummary, 'AD');
            $('#viewModifyLoading').hide();
            $('#viewAddLoading').hide();
        }
    }

    $scope.loadingMethdtoCall($scope.globalLoadingSummary, methodname)
    function viewAddhandson() {
        $scope.speedExp = /^[0-9]{1,10}$/;
        $scope.decimalExp = /^[0-9 \.]{1,10}$/;
        var loadDaata = $scope.loadingSummaryViewAddData;
        var container = document.getElementById('loadingSummaryAddHandson'), save = $('save');
        viewAddLoadingSummaryHandson = new Handsontable(container, {
            data : loadDaata,
            fixedColumnsLeft : 8,
            manualColumnFreeze : false,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
            rowHeights : 25,
            autoWrapRow: true,
          /*colWidths : [ 30, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 55, 90, 90, 90, 100 ],*/
            colHeaders : [ '', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL','BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : false
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dh40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'im20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'im40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                validator : $scope.decimalExp,
                format : '0.00',
                allowInvalid : false
            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'remarks',
                type : 'text'
            }, {
                data : 'woNumber',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'invoiceTo',
                type : 'text',
                readOnly : true
            }, {
                data : 'imCharge',
                type : 'text',
                readOnly : true

            }, {
                data : 'shipment',
                type : 'text',
                readOnly : true
            }, {
                data : 'special',
                type : 'text',
                readOnly : true
            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            }],
            onChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else if (source === 'edit') {
                    var rownum = change[0][0];
                    var rowObj = loadDaata[rownum];
                    var a = 0;
                    var tw = 0, fw = 0;
                    var M20 = rowObj.m20;
                    var M40 = rowObj.m40;
                    var M45 = rowObj.m45;
                    var D20 = rowObj.d20;
                    var D40 = rowObj.d40;
                    var D45 = rowObj.d45;
                    var R20 = rowObj.r20;
                    var R40 = rowObj.r40;
                    var OOG20 = rowObj.oog20;
                    var OOG40 = rowObj.oog40;
                    var RI20 = rowObj.rI20;
                    var RI40 = rowObj.rI40;
                    var FLEXI20 = rowObj.flexi20;
                    var FLEXI40 = rowObj.flexi40;
                    var imco20 = rowObj.im20;
                    var imco40 = rowObj.im40;
                    var oogSlotLoss = rowObj.oogslotLoss;
                    a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(oogSlotLoss)) ? 0 : parseInt(oogSlotLoss)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 2 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 38, a, 'convert');
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 36, tw, 'convert');
                    fw = 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 1 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 37, fw, 'convert');
                    if (change[0][1] == 'mH40') {
                        var MH40 = rowObj.mH40;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mH40', 0);
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }
                    }
                    if (change[0][1] == 'dh40') {
                        var DH40 = rowObj.dh40;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rH40') {
                        var RH40 = rowObj.rH40;
                        if (RH40 > R40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'rH40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'dI20') {

                        var DI20 = rowObj.dI20;
                        if (DI20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'dI40') {

                        var DI40 = rowObj.dI40;
                        if (DI40 > D40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI40', 0);
                            logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }

                    if (change[0][1] == 'dI45') {

                        var DI45 = rowObj.dI45;
                        var tD4045 = D45;
                        if (DI45 > tD4045) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI45', 0);
                            logger.logError("DI45 value should be less than or equal to the D45!");
                        }
                    }

                    if (change[0][1] == 'mI20') {

                        var MI20 = rowObj.mI20;
                        if (MI20 > M20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI20', 0);
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }
                    if (change[0][1] == 'mI40') {

                        var MI40 = rowObj.mI40;
                        if (MI40 > M40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI40', 0);
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'odo20') {

                        var ODO20 = rowObj.odo20;
                        if (ODO20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo20', 0);
                            logger.logError("ODO20 value should be less than or equal to D20!");
                        }
                    }
                    if (change[0][1] == 'odo40') {

                        var ODO40 = rowObj.odo40;
                        if (ODO40 > D40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo40', 0);
                            logger.logError("ODO40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'oogi20') {

                        var OOGI20 = rowObj.oogi20;
                        if (OOGI20 > OOG20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                            logger.logError("OOGI20 value should be less than or equal to OOG20!");
                        }
                    }
                    if (change[0][1] == 'oogi40') {

                        var OOGI40 = rowObj.oogi40;
                        if (OOGI40 > OOG40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                            logger.logError("OOGI40 value should be less than or equal to OOG40!");
                        }
                    }
                    if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                        if (oogSlotLoss != 0) {
                            if(rowObj.special!="HALF HEIGHT"  && rowObj.special!="OVERWEIGHT UNITS" && rowObj.special!="DAMAGED UNIT" && rowObj.special!="REEFER+OOG"){
                                viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogslotLoss', 0);
                                logger.logError("Please enter values for OOG20 and OOG40");
                            }
                        }
                    }

                }
            }
        });
        loadingSummaryDetails = viewAddLoadingSummaryHandson.getData();

    }
    ;
    function viewModifyhandson() {
        $scope.speedExp = /^[0-9]{1,10}$/;
        $scope.decimalExp = /^[0-9 \.]{1,10}$/;
        var loadDaata = $scope.loadingSummaryViewAddData;
        var container = document.getElementById('loadingSummaryModifyHandson'), save = $('save');
        viewModifyLoadingSummaryHandson = new Handsontable(container, {
            data : loadDaata,
            fixedColumnsLeft : 8,
            manualColumnFreeze : false,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
            rowHeights : 25,
            autoWrapRow: true,
            /*colWidths : [ 30, 100, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 55, 90, 90, 90, 100 ],*/
            colHeaders : [ '', 'Loading', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL','BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'loadingId',
                readOnly : true
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : true
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dh40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'im20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'im40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                validator : $scope.decimalExp,
                format : '0.00',
                allowInvalid : false
            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'remarks',
                type : 'text'
            }, {
                data : 'woNumber',
                type : 'numeric',
                readOnly : true
            },

            {
                data : 'invoiceTo',
                type : 'text',
                readOnly : true
            }, {
                data : 'imCharge',
                type : 'text',
                readOnly : true
            }, {
                data : 'shipment',
                type : 'text',
                readOnly : true
            }, {
                data : 'special',
                type : 'text',
                readOnly : true
            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            } ],
            afterChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else if (source === 'edit') {
                    var rownum = change[0][0];
                    var rowObj = loadDaata[rownum];
                    var a = 0;
                    var tw = 0, fw = 0;
                    var M20 = rowObj.m20;
                    var M40 = rowObj.m40;
                    var M45 = rowObj.m45;
                    var D20 = rowObj.d20;
                    var D40 = rowObj.d40;
                    var D45 = rowObj.d45;
                    var R20 = rowObj.r20;
                    var R40 = rowObj.r40;
                    var OOG20 = rowObj.oog20;
                    var OOG40 = rowObj.oog40;
                    var RI20 = rowObj.rI20;
                    var RI40 = rowObj.rI40;
                    var FLEXI20 = rowObj.flexi20;
                    var FLEXI40 = rowObj.flexi40;
                    var imco20 = rowObj.im20;
                    var imco40 = rowObj.im40;
                    var oogSlotLoss = rowObj.oogslotLoss;
                    a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(oogSlotLoss)) ? 0 : parseInt(oogSlotLoss)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 2 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 39, a, 'convert');
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 37, tw, 'convert');
                    fw = 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 1 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 38, fw, 'convert');
                    if (change[0][1] == 'mH40') {
                        var MH40 = rowObj.mH40;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mH40', 0);
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }
                    }
                    if (change[0][1] == 'dh40') {
                        var DH40 = rowObj.dh40;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rH40') {
                        var RH40 = rowObj.rH40;
                        if (RH40 > R40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'rH40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'dI20') {

                        var DI20 = rowObj.dI20;
                        if (DI20 > D20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'dI40') {

                        var DI40 = rowObj.dI40;
                        var tD4045 = D40 + D45;
                        if (DI40 > tD4045) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI40', 0);
                            logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }

                    if (change[0][1] == 'dI45') {

                        var DI45 = rowObj.dI45;
                        var tD4045 = D45;
                        if (DI45 > tD4045) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI45', 0);
                            logger.logError("DI45 value should be less than or equal to the D45!");
                        }
                    }

                    if (change[0][1] == 'mI20') {

                        var MI20 = rowObj.mI20;
                        if (MI20 > M20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI20', 0);
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }
                    if (change[0][1] == 'mI40') {

                        var MI40 = rowObj.mI40;
                        if (MI40 > M40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI40', 0);
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'odo20') {

                        var ODO20 = rowObj.odo20;
                        if (ODO20 > D20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo20', 0);
                            logger.logError("ODO20 value should be less than or equal to D20!");
                        }
                    }
                    if (change[0][1] == 'odo40') {

                        var ODO40 = rowObj.odo40;
                        if (ODO40 > D40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo40', 0);
                            logger.logError("ODO40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'oogi20') {

                        var OOGI20 = rowObj.oogi20;
                        if (OOGI20 > OOG20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                            logger.logError("OOGI20 value should be less than or equal to OOG20!");
                        }
                    }
                    if (change[0][1] == 'oogi40') {

                        var OOGI40 = rowObj.oogi40;
                        if (OOGI40 > OOG40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                            logger.logError("OOGI40 value should be less than or equal to OOG40!");
                        }
                    }
                    if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                        if (oogSlotLoss != 0) {
                            if(rowObj.special!="HALF HEIGHT" && rowObj.special!="OVERWEIGHT UNITS" && rowObj.special!="DAMAGED UNIT" && rowObj.special!="REEFER+OOG"){
                                viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogslotLoss', 0);
                                logger.logError("Please enter values for OOG20 and OOG40");
                            }
                        }
                    }
                }
            }

        });
        loadingSummaryDetails = viewModifyLoadingSummaryHandson.getData();
    }

    if (methodname === "ModifyView") {
        $('#viewModifyLoading').show();
        $('#viewAddLoading').hide();
    } else if (methodname === "AddView") {
        $('#viewAddLoading').show();
        $('#viewModifyLoading').hide();
    }

    $scope.globalCheckBox = function(checkBoxValue) {
        if (!checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
        } else if (checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
        }
    };
    $scope.globalCheckBox1 = function(checkBoxValue) {
        if ((methodname === "AddView") || (methodname === "AdminView")) {
            var obj = viewAddLoadingSummaryHandson;
        } else if (methodname === "ModifyView") {
            var obj = viewModifyLoadingSummaryHandson;
        }

        if (!checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
            obj.loadData(loadingSummaryDetails);
        } else if (checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
            obj.loadData(loadingSummaryDetails);
        }
    };

    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    /**
     * Gloabl Error Dialog Box
     */
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        $state.go("app.operations.loading.loadingsummary");
        ngDialog.close();
    }

    /**
     * Confirmation Alert Notifications
     */
    $scope.openNotification = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'LoadingSummaryConfrm',
            scope : $scope,

        });
    }
    $scope.confirmNotification = function(result) {

        if (result) {
            $scope.isClose = true;
        } else {
            $scope.isClose = false;
        }
        ngDialog.close();

        return $scope.isConfirm;
    }

});

'use strict';
app.controller('loadingSummaryNILAddctrl', function($scope, toaster, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, LoadingSummaryErrorService, ngDialog) {


	var loadingSummaryDetailsNIL = {};
    $scope.globalLoadingSummary = $stateParams;
	var viewAddLoadingSummaryHandsonNIL;
	$scope.subSlotList = [];
	$scope.slotList = [];
	$scope.mloList = [];
	$scope.fpodList = [];
	$scope.vesselList = [];
	$scope.stackList = [];
	$scope.hansonsubslotList = [];
	$scope.hansonslotList = [];
	$scope.defaultvesselList = [];
	$scope.hansonfpodList = [];
	$scope.hansonstackList = [];
	$scope.podListhands = [];
	$scope.nilcheck = false;
	
	$scope.loadingSummaryAdd = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        countDays : ''
    }
    
    $scope.loadingSummaryAdd.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryAdd.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryAdd.pol = $scope.globalLoadingSummary.pol;


	$scope.getViewAddNILLoadingSummary = function(loadingSummary) {

		var addloadingSummaryData = {
			'vessel': loadingSummary.vessel,
			'voyage': loadingSummary.voyage,
			'pol': loadingSummary.pol,
			'pod': loadingSummary.pod,
			'slot': loadingSummary.slot,
			'stack': loadingSummary.stack,
			'mloName': loadingSummary.mloName,
		}

		$http.post('app/loadingSummary/viewaddNILLoadingSummary', addloadingSummaryData).success(function(result) {
			$scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
			if (result.success) {
				$scope.loadingSummaryAdd.sailingDate = result.sailingDate;
				$scope.loadingSummaryAdd.countDays = result.countDays;
				if (result.addLoadingSummary.length > 0) {
					$scope.loadingSummaryViewAddNILData = result.addLoadingSummary;
					$scope.getDropdownvalue();
					$scope.globalCheck = true;
					$scope.nilcheck = false;
					// Handson Called in getDropDownvalue.... Please check down!
					//viewAddNILhandson();
				}
			} else if (result.message != ''){
				logger.logError(result.message);
				$state.go('app.operations.loading.loadingsummary');				
			}else if (angular.isDefined($scope.errorCode)) {
				$scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
				$scope.openErrorDialog($scope.errorValue);
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	}

	
	$scope.loadSummaryNIL = function(loadingSummaryAdd) {

		var insertcheck = true;
		$('#add').attr('disabled', true);
		angular.forEach(loadingSummaryDetailsNIL, function(row, ind) {
			
			
		var pollist = row.pol.split('-');
		var podlist = row.pod.split('-');
		
			var polSeq = parseInt(pollist[0], 10);
			var podSeq = parseInt(podlist[0], 10);
		
			if (row.pol == null || row.pol == undefined || row.pol == '') {
				logger.logError("Please provide the POL!");
				insertcheck = false;
			}
			if (row.pod == null || row.pod == undefined || row.pod == '') {
				logger.logError("Please provide the POD!");
				insertcheck = false;
			}
			if (row.slotId == null || row.slotId == undefined || row.slotId == '') {
				row.slotId = 'MARSALINER';
			}
			if (row.subSlotId == null || row.subSlotId == undefined || row.subSlotId == '') {
				row.subSlotId = 'MARSALINER';
			}
			if (row.fpod == null || row.fpod == undefined || row.fpod == '') {
				logger.logError("Please provide the FPOD!");
				insertcheck = false;
			}
			if (polSeq > podSeq ) {
				logger.logError("POD Seq should not be lesser or equal to POL Seq..!");
				insertcheck = false;
			}

		});

		if (insertcheck) {

			var jsonData = {
				'vessel': loadingSummaryAdd.vessel.id,
				'voyage': loadingSummaryAdd.voyage,
				'pol': loadingSummaryAdd.pol,
				'rotationNo': loadingSummaryAdd.rotationNo,
				'sailingDate': loadingSummaryAdd.sailingDate,
				'listLoadingSummary': loadingSummaryDetailsNIL,
				'methodName': 'Add'
			}
			$http.post('app/loadingSummary/loadingSummaryNILLoad', jsonData).success(function(data) {
				if (data.success) {
					logger.logSuccess("Loaded Successfully!");
					$state.go('app.operations.loading.loadingsummary');
					$('#add').attr('disabled', false);
				} else {
					if (data.message != '') {
						logger.logError(data.message);
					} else {
						logger.logError("Error While inserting NIL Loadings!");
					}
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		}
	}

	$scope.getViewAddNILLoadingSummary($scope.globalLoadingSummary);
	$('#viewAddNILLoading').show();



	$scope.getDropdownvalue = function() {

		$http.post('booking/request/getPodListFORNILLoading', $scope.globalLoadingSummary.voyage).success(function(data) {

			$scope.hansonpod = [];
			angular.forEach(data.podList, function(value, key) {
				$scope.hansonpod.push(value.portCode);

			});
			$scope.podListhands = angular.copy($scope.hansonpod);

		}).error(function(data) {
		});

		$http.get('booking/request/dropdownLists?formCode=' + $('#form_code_id').val()).success(function(data) {
			$scope.slotList = data.slotList;
			$scope.subSlotList = data.subSlotList;
			$scope.mlo = data.mloList;
			angular.forEach(data.mloList, function(value, key) {
				$scope.mloList.push(value.mloshort);
			});

			// $scope.mloList = data.mloList;
			$scope.fpodList = data.fpodList;
			$scope.vesselList = data.vesselList;
			// $scope.voyageList = data.voyageDirectList;
			$scope.stackList = data.stackList;
			$scope.hansonstack = [];
			$scope.hansonslot = [];
			$scope.hansonSubslot = [];
			$scope.hansonfpod = [];

			angular.forEach(data.slotList, function(value, key) {
				$scope.hansonslot.push(value.slotShortName);
			});

			angular.forEach(data.subSlotList, function(value, key) {
				$scope.hansonSubslot.push(value.slotShortName);
			});

			$scope.hansonslotList = $scope.hansonslot;
			$scope.hansonsubslotList = $scope.hansonSubslot;

			angular.forEach(data.fpod, function(value, key) {
				$scope.hansonfpod.push(value.id);

			});
			angular.forEach(data.stackList, function(value, key) {
				$scope.hansonstack.push(value.stackCode);
			});
			$scope.hansonfpodList = angular.copy($scope.hansonfpod);
			$scope.defaultvesselList = angular.copy($scope.vesselList);
			$scope.hansonstackList = $scope.hansonstack;

			viewAddNILhandson();

		});

	};

	function viewAddNILhandson() {
		$scope.speedExp = /^[0-9]{1,10}$/;
		$scope.decimalExp = /^[0-9 \.]{1,10}$/;
		var loadDaata = $scope.loadingSummaryViewAddNILData;
		var container = document.getElementById('loadingSummaryAddNILHandson'), save = $('save');
		viewAddLoadingSummaryHandsonNIL = new Handsontable(container, {
			data: loadDaata,
			manualColumnFreeze: false,
			contextMenu: false,
			nativeScrollbars: true,
			formulas: true,
			rowHeights: 25,
			autoWrapRow: true,
			/*colWidths : [ 30, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 55, 90, 90, 90, 100 ],*/
			colHeaders: ['', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL', 'BILLING TERMS'],
			columns: [{
				data: 'defaultcheckBoxId',
				type: 'checkbox',
			}, {
				data: 'mloName',
				type: 'text',
				readOnly: true
			}, {
				data: 'stack',
				type: 'autocomplete',
				source: $scope.hansonstackList,
				allowInvalid: true
			}, {
				data: 'pol',
				type: 'text',
				readOnly: true
			}, {
				data: 'pod',
				type: 'autocomplete',
				source: $scope.podListhands,
				strict: true,
				allowInvalid: true
			}, {
				data: 'fpod',
				type: 'autocomplete',
				source: $scope.hansonfpodList,
				strict: true,
				allowInvalid: true
			}, {
				data: 'slotId',
				type: 'autocomplete',
				source: $scope.hansonslotList,
				strict: true,
				allowInvalid: true
			}, {
				data: 'subSlotId',
				type: 'autocomplete',
				source: $scope.hansonsubslotList,
				strict: true,
				allowInvalid: true
			}, {
				data: 'm20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'm40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'm45',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'd20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'd40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'd45',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'r20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'r40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'oog20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'oog40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'rI20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'rI40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'mH40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'dh40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'rH40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'dI20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'dI40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'dI45',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'mI20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'mI40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'odo20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'odo40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'oogi20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'oogi40',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'flexi20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'flexi40',
				type: 'numeric',
				readOnly: true

			}, {
				data: 'im20',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'im40',
				type: 'numeric',
				readOnly: true

			}, {
				data: 'total20',
				type: 'numeric',
				readOnly: true

			}, {
				data: 'total40',
				type: 'numeric',
				readOnly: true

			}, {
				data: 'totalTues',
				type: 'numeric',
				readOnly: true

			}, {
				data: 'weight',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'oogslotLoss',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'remarks',
				type: 'text',
				readOnly: true
			}, {
				data: 'woNumber',
				type: 'numeric',
				readOnly: true
			}, {
				data: 'invoiceTo',
				type: 'text',
				readOnly: true
			}, {
				data: 'imCharge',
				type: 'text',
				readOnly: true

			}, {
				data: 'shipment',
				type: 'text',
				readOnly: true
			}, {
				data: 'special',
				type: 'text',
				readOnly: true
			}, {
				data: 'billingTerms',
				type: 'text',
				readOnly: true
			}],
			onChange: function(change, source) {


				if (source === 'loadData') {
					return;
				} else {

					var rownum = change[0][0];
					
					 if (change[0][1] == 'pol' || change[0][1] == 'pod') {
						
                            var seqofpod, seqofpol;
                            var pol = viewAddLoadingSummaryHandsonNIL.getDataAtRowProp(rownum, 'pol');
                            var pod = viewAddLoadingSummaryHandsonNIL.getDataAtRowProp(rownum, 'pod');
                            seqofpol = pol.split('-');
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpod = pod.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol)) {
                                seqofpol = pol.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                                if (Number(seqofpol[0]) > Number(seqofpod[0])) {
                                    logger.logError("POD SEQ should be greater than POL SEQ!");
                                    viewAddLoadingSummaryHandsonNIL.setDataAtRowProp(rownum, 'pod', '');
                                }
                                if ((pol == pod)) {
									logger.logError("POL and POD values should be different!");
									viewAddLoadingSummaryHandsonNIL.setDataAtRowProp(rownum, 'pod', '');
                                }
                                if (seqofpod[1] == undefined) {
                                    logger.logError("Please select a valid pod.");
                                    viewAddLoadingSummaryHandsonNIL.setDataAtRowProp(rownum, 'pod', '');
                                }
                                if (seqofpol[1] == undefined) {
                                    logger.logError("Please select a valid pol.");
                                }
                            }

                        }

					if (change[0][1] == 'slotId') {
						var slot = viewAddLoadingSummaryHandsonNIL.getDataAtRowProp(rownum, 'slotId');
						viewAddLoadingSummaryHandsonNIL.setDataAtRowProp(rownum, 'subSlotId', slot, 'loadData');

					}

					if (change[0][1] == 'pod') {

						var pod = viewAddLoadingSummaryHandsonNIL.getDataAtRowProp(rownum, 'pod');
						var podValue = pod.split('-');

						viewAddLoadingSummaryHandsonNIL.setDataAtRowProp(rownum, 'fpod', podValue[1], 'loadData');
					}
				}
			}
		});
		loadingSummaryDetailsNIL = viewAddLoadingSummaryHandsonNIL.getData();

	}
	;

	viewAddNILhandson();


	$scope.globalCheckBox1 = function(checkBoxValue) {
		var obj = viewAddLoadingSummaryHandsonNIL;

		angular.forEach(loadingSummaryDetailsNIL, function(value, index) {
			loadingSummaryDetailsNIL[index].defaultcheckBoxId = true;
			$scope.globalCheck = true;
		});
		obj.loadData(loadingSummaryDetailsNIL);

	};

	$scope.cancelloadingsummary = function() {
		$state.go("app.operations.loading.loadingsummary");
	}



});
	
'use strict';
app.controller('loadingSummaryEditctrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, LoadingSummaryErrorService, ngDialog) {
    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    var methodname = $stateParams.method;
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        sailingDate : '',
        slot : '',
        stack : ''
    }
    $scope.globalLoadingSummary = $stateParams;
    $scope.loadingSummaryAdd = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : ''
    }
    $scope.loadingSummaryValidate = {
        isView : false,
        isEdit : false,
        isAdminView : false
    }
    $('#LoadingSummaryDetailsforSlot').hide();
    var loadingSummaryDetails = {};
    var globalRowCollection = [];
    $scope.loadingSummaryViewAddData = [];

    $scope.loadingSummaryAdd.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryAdd.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryAdd.pol = $scope.globalLoadingSummary.pol;
    $scope.loadingSummaryAdd.sailingDate = $scope.globalLoadingSummary.sailingDate;


    /**
     * Get View Approve Details
     */

    $scope.getViewApproveLoadingSummary = function(loadingSummary) {
        var addViewloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'sailingDate' : loadingSummary.sailingDate,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
        }
        $http.post('app/loadingSummary/viewApproveLoadingSummary', addViewloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                $scope.voyageAlert = result.voyageAlert;
                $scope.loadingSummaryAdd.sailingDate = result.sailingDate;
                $scope.loadingSummaryAdd.countDays = result.countDays;
                if (result.addLoadingSummary != null && result.addLoadingSummary != undefined && result.addLoadingSummary != '' && result.addLoadingSummary.length > 0) {
                    globalRowCollection = result.addLoadingSummary;
                    $scope.rowCollectionView = result.addLoadingSummary;
                    $scope.globalCheck = true;
                    $('#isEdit').hide();
                    $('#isView').show();
                    $scope.slotList = result.slotList;
                    $scope.SlotWiseDetails=result.slotWiseDetails;
                    $scope.totSubSlot=result.subTotalslotWiseDetails;
                    $('#LoadingSummaryDetailsforSlot').show();
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                    $scope.openErrorDialog($scope.errorValue);
                }
            } else if ("charterHire" === $scope.errorCode) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.errorValue = $scope.errorValue + ' : ' + result.sailingDate;
                $scope.openErrorDialog($scope.errorValue);
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    };
    /**
     * Load Approve View Details
     */
    $scope.loadViewApproveSummary = function(loadingSummaryAdd) {
        var totalcount = 0;
        var error = false;
        angular.forEach(globalRowCollection, function(value, key) {
            if (value.defaultcheckBoxId) {
                totalcount = totalcount + 1;
            }
        })
        for ( var i = 0; i < totalcount; i++) {
            var mlo = "";
            if (globalRowCollection[i].defaultcheckBoxId) {
                mlo = globalRowCollection[i].mloName;
                var pod = globalRowCollection[i].pod;
                for ( var j = 0; j < totalcount; j++) {
                    var mlo1 = globalRowCollection[j].mloName;
                    if ((pod == globalRowCollection[j].pod) && (mlo == mlo1) && (!globalRowCollection[i].defaultcheckBoxId)) {
                        var c = mlo + " is having one more loading to approval"
                        error = true;
                        totalcount = 0;
                        break;
                    }
                }

            }
        }
        if (totalcount > 0) {
            var cnfrm1 = true; 
            if($scope.voyageAlert){
                cnfrm1 =    confirm("The Voyage start date is before 01/05/2018. Do you still want to continue in MARSALINER? ");
            }
			if (cnfrm1) {
				// -- Logic for showing popup
				let exceededList = checkIfApprovedDateExceeded1(globalRowCollection);
				if (exceededList.length > 0) {
					$scope.jsonData = {
							vessel : loadingSummaryAdd.vessel,
							voyage: loadingSummaryAdd.voyage,
							pol: loadingSummaryAdd.pol,
							pod: loadingSummaryAdd.pod,
							rotationNo: loadingSummaryAdd.rotationNo,
							sailingDate: loadingSummaryAdd.sailingDate,
							listLoadingSummary: globalRowCollection
						}
					ngDialog.open({
						template: 'approve_popup_normal',
						scope: $scope
					});
				}else{
						$scope.disflag = true;
						var jsonData = {
							'vessel': loadingSummaryAdd.vessel,
							'voyage': loadingSummaryAdd.voyage,
							'pol': loadingSummaryAdd.pol,
							'pod': loadingSummaryAdd.pod,
							'rotationNo': loadingSummaryAdd.rotationNo,
							'sailingDate': loadingSummaryAdd.sailingDate,
							'listLoadingSummary': globalRowCollection
						}
						$http.post('app/loadingSummary/loadingSummaryApprove', jsonData).success(function(data) {
							if (data.success) {
								if (data.code === "1") {
									logger.logSuccess("Approved Successfully!");
									$state.go('app.operations.loading.flsSlotVarianceView', ({ voyage: loadingSummaryAdd.voyage, pol: loadingSummaryAdd.pol, pod: "%3%", slot: "%4%", mlo: "%5%" }));
								} else if (data.code === "0") {
									logger.logSuccess("Approved Successfully!");
									$state.go('app.operations.loading.loadingsummary');
								}
								$scope.disflag = false;
							} else {
								logger.logError(data.errors[0]);
								$scope.disflag = false;
							}
						}).error(function(data) {
							console.log("data" + data);
						});
					}
			}


        } else {
            $scope.disflag = false;
            if (error) {
                logger.logError(c);
            } else {
                logger.logError("Please select record to Approve");
            }

        }

    };
    
    $scope.popconfirm = function(popupReason) {
		if(popupReason != undefined && popupReason != ''){ 
			$scope.disflag = true;
			ngDialog.close(); 
			var jsonData = {
				'vessel': $scope.jsonData.vessel,
				'voyage': $scope.jsonData.voyage,
				'pol': $scope.jsonData.pol,
				'pod': $scope.jsonData.pod,
				'rotationNo': $scope.jsonData.rotationNo,
				'sailingDate': $scope.jsonData.sailingDate,
				'listLoadingSummary': $scope.jsonData.listLoadingSummary,
				'exceededLoadingIds': $scope.exceededLoadingIds,
				'reason': popupReason
			}
			$http.post('app/loadingSummary/loadingSummaryApprove', jsonData).success(function(data) {
				if (data.success) {
					if (data.code === "1") {
						logger.logSuccess("Approved Successfully!");
						$state.go('app.operations.loading.flsSlotVarianceView', ({ voyage: $scope.jsonData.voyage, pol: $scope.jsonData.pol, pod: "%3%", slot: "%4%", mlo: "%5%" }));
					} else if (data.code === "0") {
						logger.logSuccess("Approved Successfully!");
						$state.go('app.operations.loading.loadingsummary');
					}
					$scope.disflag = false;
				} else {
					logger.logError(data.errors[0]);
					$scope.disflag = false;
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		}else{
			 logger.logError("Please provide the reason for the Approval Delay!");
		} 
	}

	$scope.popupCancel = function() {
        ngDialog.close();    
    }

    /**
     * Get Admin Approve view Details
     */
    $scope.getViewAdminApproveLoadingSummary = function(loadingSummary) {
        var approveViewloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
        }
        $http.post('app/loadingSummary/viewAdminApproveLoadingSummary', approveViewloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.addLoadingSummary!=null && result.addLoadingSummary.length > 0) {
                $scope.voyageAlert = result.voyageAlert;
                $scope.rowCollectionView = result.addLoadingSummary;
                $scope.globalCheck = true;
                viewApprovehandson();
           } else if (result.addLoadingSummary==null || result.addLoadingSummary.length == 0)  {
               if ("charterHire" === $scope.errorCode) {
                   $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                   $scope.errorValue = $scope.errorValue + ' : ' + result.sailingDate;
                   $scope.openErrorDialog($scope.errorValue);
               }else if ("data.arrivalrpt" === $scope.errorCode){
                   $scope.errorValue = LoadingSummaryErrorService.errorName('data.arrivalrpt');
                   $scope.openErrorDialog($scope.errorValue);   
               }else{
                   $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                   $scope.openErrorDialog($scope.errorValue);   
               }
            }
               
        }).error(function(data) {
            console.log("data" + data);
        });

    };

    var viewApprLoadingSummaryHandson;
    function viewApprovehandson() {
        var loadData = $scope.rowCollectionView;
        var container = document.getElementById('loadingSummaryApproveHandson');
        viewApprLoadingSummaryHandson = new Handsontable(container, {
            data : loadData,
            rowHeights : 35,
            fixedColumnsLeft : 9,
            manualColumnFreeze : false,
            autoWrapRow: true,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
         /*   colWidths : [ 30, 70, 90, 90, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 55, 55, 65, 65, 70, 55, 50, 250, 55, 75, 75, 75, 75 ],*/
            colHeaders : [ '', 'Vessel', 'Voyage', 'Sailing Dt', 'Cust.', 'POL', 'POD', 'FPOD', 'Stack', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOT-20(s)', 'TOT-40(s)', 'TOT', 'WGT', 'OOG SL', 'REMARKS', 'WO', 'INVOICE-TO', 'IM CHARGE', 'SHIPMENT', 'SPECIAL','BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'vessel',
                readOnly : true
            }, {
                data : 'voyage',
                readOnly : true
            }, {
                data : 'sailingDate',
                readOnly : true
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'm40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'm45',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'd20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'd40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'd45',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'r20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'r40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'oog20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'oog40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'rI20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'rI40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'mH40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'dh40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'rH40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'dI20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'dI40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'dI45',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'mI20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'mI40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'odo20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'odo40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'oogi20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'oogi40',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'flexi20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'flexi40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'im20',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'im40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                format : '0.00',
                readOnly : true

            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                readOnly : true
            }, {
                data : 'remarks',
                type : 'text',
                readOnly : true

            }, {
                data : 'woNumber',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'invoiceTo',
                readOnly : true
            }, {
                data : 'imCharge',
                readOnly : true
            }, {
                data : 'shipment',
                readOnly : true
            }, {
                data : 'special',
                readOnly : true
            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            } ],
        });
        loadingSummaryDetails = viewApprLoadingSummaryHandson.getData();
    }

    $scope.globalCheckBoxApprove = function(checkBoxValue) {
        var obj = viewApprLoadingSummaryHandson;
        if (!checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
            obj.loadData(loadingSummaryDetails);
        } else if (checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
            obj.loadData(loadingSummaryDetails);
        }
    };

     $scope.loadAdminApproveSummary = function() {
        $scope.confirmedApproveList=[];
        $scope.confirmedApproveList = $filter('filter')(loadingSummaryDetails, {
            defaultcheckBoxId : true
        }, true);
        if ($scope.confirmedApproveList.length > 0) {
            var cnfrm1 = true; 
            if($scope.voyageAlert){
                cnfrm1 =    confirm("The Voyage start date is before 01/05/2018. Do you still want to continue in MARSALINER? ");
            }
			if(cnfrm1){
				// -- Logic for showing popup
				let exceededList = checkIfApprovedDateExceeded($scope.confirmedApproveList);
				if (exceededList.length > 0) {
					showApprovedDateExceededPopup();
					return;
				}
				$scope.loadingSummaryAdminApproveSaveData('');
			}
			
        } else {
            $scope.disflag = false;
            logger.logError("Please select record to Approve");
        }

	};

	// -- Added Popup Logic



	function showApprovedDateExceededPopup() {
		ngDialog.close();
		ngDialog.open({
			template: 'approve_popup',
			scope: $scope,
			controller: 'loadingSummaryDelayedPopupCtrl'
		});
	}


	$scope.loadingSummaryAdminApproveSaveData = function(delayReason) {
		
		ngDialog.close();

		$scope.disflag = true;
		var jsonData = {
			'vessel': $scope.loadingSummaryAdd.vessel,
			'voyage': $scope.loadingSummaryAdd.voyage,
			'listLoadingSummary': $scope.confirmedApproveList,
			'exceededLoadingIds': $scope.exceededLoadingIds,
			'reason': delayReason
		}
		

		$http.post('app/loadingSummary/loadingSummaryAdminApprove', jsonData).success(function(data) {
			if (data.success) {
				logger.logSuccess("Approved Successfully!");
				$state.go('app.operations.loading.loadingsummary');
				$scope.disflag = false;
			} else {
				logger.logError(data.errors[0]);
				$scope.disflag = false;
			}
		}).error(function(data) {
			console.log("data" + data);
		});
		
	}
    
	function checkIfApprovedDateExceeded(confirmedApproveList) {
		
		let exceededList = [];

		confirmedApproveList.forEach(function(element) {
			var sailingDateStr = element.sailingDate;

			var parts = sailingDateStr.split(/[\/\s:]+/);
			var sailingDate = new Date(parts[2], parts[1] - 1, parts[0], parts[3], parts[4]);
			var currentDate = new Date();
			var differenceInMs = currentDate - sailingDate;

			// Convert the difference from milliseconds to days
			var differenceInDays = differenceInMs / (1000 * 60 * 60 * 24);

			if (differenceInDays > 1.0) {
				exceededList.push(element.loadingId);
			}

		});
		
					
		$scope.exceededLoadingIds = exceededList.join(', ');
		console.log("EXCEEEDED IDS = " + $scope.exceededLoadingIds);
		return $scope.exceededLoadingIds;

	}
	
	function checkIfApprovedDateExceeded1(confirmedApproveList) {

		let exceededList = [];

		confirmedApproveList.forEach(function(element) {
			var sailingDateStr = $scope.loadingSummaryAdd.sailingDate;

			var parts = sailingDateStr.split(/[\/\s:]+/);
			var sailingDate = new Date(parts[2], parts[1] - 1, parts[0], parts[3], parts[4]);
			var currentDate = new Date();
			var differenceInMs = currentDate - sailingDate;

			// Convert the difference from milliseconds to days
			var differenceInDays = differenceInMs / (1000 * 60 * 60 * 24);

			if (differenceInDays > 1.0) {
				exceededList.push(element.loadingId);
			}

		});


		$scope.exceededLoadingIds = exceededList.join(', ');
		console.log("EXCEEEDED IDS = " + $scope.exceededLoadingIds);
		return $scope.exceededLoadingIds;

	}


    /**
     * Get Edit Loading SummaryDetails while on ListRow
     */

    $scope.getEditLoadingSummaryDetails = function(loadingSummary) {
        var loadingSummaryid = loadingSummary.loadingId;
        var voyage = loadingSummary.voyage;
        var url = 'app/loadingSummary/viewUpdateLoadingSummary?loadingId= ' + loadingSummaryid + '&voyage=' + voyage;
        $http.post(url).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                $scope.loadingSummaryAdd.sailingDate = result.addLoadingSummary[0].sailingDate;
                $scope.loadingSummaryAdd.pol = result.addLoadingSummary[0].pol;
                if (result.addLoadingSummary) {
                    $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                    viewhandson();
                    $('#isEdit').show();
                    $('#isView').hide();
                }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }
    $('#validSailingDates').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    /**
     * Update Loading Summary while On List Row
     */
    $scope.update = function(loadingSummaryAdd) {
        var jsonData = {
            'vessel' : loadingSummaryAdd.vessel,
            'voyage' : loadingSummaryAdd.voyage,
            'pol' : loadingSummaryAdd.pol,
            'rotationNo' : loadingSummaryAdd.rotationNo,
            'sailingDate' : loadingSummaryAdd.sailingDate,
            'listLoadingSummary' : loadingSummaryDetails,
        }
        $http.post('app/loadingSummary/updateLoadingSummary', jsonData).success(function(data) {
            if (data.success) {
                logger.logSuccess("Updated Successfully!");
                $state.go('app.operations.loading.loadingsummary');
            } else {
                logger.logError(data.errors[0]);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    /**
     * Method To Call
     */
    $scope.loadingMethdtoCall = function(globalloadingSummarValues, methodNName) {
        switch (methodNName) {
        case 'ApproveView':
            $scope.getViewApproveLoadingSummary($scope.globalLoadingSummary);
            $scope.loadingSummaryValidate.isView = true;
            break;
        case 'AdminApproveView':
            $scope.getViewAdminApproveLoadingSummary($scope.globalLoadingSummary);
            $scope.loadingSummaryValidate.isAdminView = true;
            $scope.itemsByPage = 150;
            break;
        case 'editLoadingSummary':
            $scope.getEditLoadingSummaryDetails($scope.globalLoadingSummary);
            $scope.loadingSummaryValidate.isEdit = true;
            break;
        }
    }
    $scope.loadingMethdtoCall($scope.globalLoadingSummary, methodname);

    /**
     * Check Box Validates
     */

    $scope.globalCheckBox = function(checkBoxValue) {
        if (!checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
        } else if (checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
        }
    };
    /**
     * Cancel Loading Summary
     */
    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    /**
     * Open & close Error Messages using dialog Box
     */
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        $state.go("app.operations.loading.loadingsummary");
        ngDialog.close();
    }

    /**
     * Handson for EditLoadingSummary
     */

    function viewhandson() {
        $scope.speedExp = /^[0-9]{1,10}$/;
        $scope.decimalExp = /^[0-9 \.]{1,10}$/;
        var loadData = $scope.loadingSummaryViewAddData;
        var container = document.getElementById('loadingSummaryUpdateHandson'), save = $('save'), viewModifyLoadingSummaryHandson;
        viewModifyLoadingSummaryHandson = new Handsontable(container, {
            data : loadData,
            fixedColumnsLeft : 9,
            manualColumnFreeze : false,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
            autoWrapRow: true,
            rowHeights : 25,
            /*colWidths : [ 30, 100, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 35, 90, 90, 90, 100 ],*/
            colHeaders : [ '', 'Loading', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL', 'BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'loadingId',
                readOnly : true
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : true
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dh40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'im20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'im40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                validator : $scope.decimalExp,
                format : '0.00',
                allowInvalid : false

            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'remarks',
                type : 'text'

            }, {
                data : 'woNumber',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'invoiceTo',
                readOnly : true
            }, {
                data : 'imCharge',
                readOnly : true
            }, {
                data : 'shipment',
                readOnly : true
            }, {
                data : 'special',
                type : 'text',
                readOnly : true
            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            } ],
            afterChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else if (source === 'edit') {
                    var rownum = change[0][0];
                    var rowObj = loadData[rownum];
                    var a = 0;
                    var tw = 0, fw = 0;
                    var M20 = rowObj.m20;
                    var M40 = rowObj.m40;
                    var M45 = rowObj.m45;
                    var D20 = rowObj.d20;
                    var D40 = rowObj.d40;
                    var D45 = rowObj.d45;
                    var R20 = rowObj.r20;
                    var R40 = rowObj.r40;
                    var OOG20 = rowObj.oog20;
                    var OOG40 = rowObj.oog40;
                    var RI20 = rowObj.rI20;
                    var RI40 = rowObj.rI40;
                    var FLEXI20 = rowObj.flexi20;
                    var FLEXI40 = rowObj.flexi40;
                    var imco20 = rowObj.im20;
                    var imco40 = rowObj.im40;
                    var oogSlotLoss = rowObj.oogslotLoss;
                    a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(oogSlotLoss)) ? 0 : parseInt(oogSlotLoss)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 2 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 39, a, 'convert');
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 37, tw, 'convert');
                    fw = 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 1 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40));
                    viewModifyLoadingSummaryHandson.setDataAtCell(rownum, 38, fw, 'convert');
                    if (change[0][1] == 'mH40') {
                        var MH40 = rowObj.mH40;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mH40', 0);
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }
                    }
                    if (change[0][1] == 'dh40') {
                        var DH40 = rowObj.dh40;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rH40') {
                        var RH40 = rowObj.rH40;
                        if (RH40 > R40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'rH40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'dI20') {

                        var DI20 = rowObj.dI20;
                        if (DI20 > D20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'dI40') {

                        var DI40 = rowObj.dI40;
                        var tD4045 = D40 + D45;
                        if (DI40 > tD4045) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI40', 0);
                            logger.logError("DI40 value should be less than or equal to sum of D40 and D45!");
                        }
                    }

                    if (change[0][1] == 'dI45') {

                        var DI45 = rowObj.dI45;
                        var tD4045 = D45;
                        if (DI45 > tD4045) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI45', 0);
                            logger.logError("DI45 value should be less than or equal to the D45!");
                        }
                    }

                    if (change[0][1] == 'mI20') {

                        var MI20 = rowObj.mI20;
                        if (MI20 > M20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI20', 0);
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }
                    if (change[0][1] == 'mI40') {

                        var MI40 = rowObj.mI40;
                        if (MI40 > M40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI40', 0);
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'odo20') {

                        var ODO20 = rowObj.odo20;
                        if (ODO20 > D20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo20', 0);
                            logger.logError("ODO20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'odo40') {

                        var ODO40 = rowObj.odo40;
                        if (ODO40 > D40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo40', 0);
                            logger.logError("ODO40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'oogi20') {

                        var OOGI20 = rowObj.oogi20;
                        if (OOGI20 > OOG20) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                            logger.logError("OOGI20 value should be less than or equal to OOG20!");
                        }
                    }

                    if (change[0][1] == 'oogi40') {

                        var OOGI40 = rowObj.oogi40;
                        if (OOGI40 > OOG40) {
                            viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                            logger.logError("OOGI40 value should be less than or equal to OOG40!");
                        }
                    }
                    
                    if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                        if (oogSlotLoss != 0) {
                            if(rowObj.special!="HALF HEIGHT" && rowObj.special!="OVERWEIGHT UNITS" && rowObj.special!="DAMAGED UNIT" && rowObj.special!="REEFER+OOG"){
                                viewModifyLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogslotLoss', 0);
                                logger.logError("Please enter values for OOG20 and OOG40");
                            }
                        }
                    }

                }
            }
        });
        /*
         * viewModifyLoadingSummaryHandson.updateSettings({ cells :
         * function(row, col, prop) { var cellProperties = {}; var rowObj =
         * viewModifyLoadingSummaryHandson.getData()[row]; if(typeof rowObj
         * !="undefined"){ var rowObj =
         * viewModifyLoadingSummaryHandson.getData()[row]; if(typeof rowObj
         * !="undefined"){ if
         * (viewModifyLoadingSummaryHandson.getData()[row]['flag'] === '1' &&
         * col !=0) { cellProperties.readOnly = true; cellProperties.renderer =
         * firstRowRenderer; } } }
         * 
         * return cellProperties; } });
         */
        loadingSummaryDetails = viewModifyLoadingSummaryHandson.getData();
    }
    /*
     * function firstRowRenderer(instance, td, row, col, prop, value,
     * cellProperties) { Handsontable.renderers.TextRenderer.apply(this,
     * arguments); td.style.color = 'green'; td.style.background = '#CEC'; };
     */
    $scope.printloadingsummary = function() {
        var url = 'app/loadingSummary/printApproveLoading/' + $scope.globalLoadingSummary.voyage + '/' + $scope.globalLoadingSummary.pol + '/' + $scope.globalLoadingSummary.pod + '/' + $scope.globalLoadingSummary.slot + '/' + $scope.globalLoadingSummary.stack + '/0';
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

});
app.factory('LoadingSummaryService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        vessel : function(voyageCode) {
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});


app.controller('loadingSummaryDelayedPopupCtrl', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $state, sharedProperties) {
	
	$scope.popupReason = "";
	
	$scope.popupConfirm = function() {
		ngDialog.close();
		$scope.loadingSummaryAdminApproveSaveData($scope.popupReason);
	}

	$scope.popupCancel = function() {
        ngDialog.close();    
    }
    
});
