'use strict';
app.controller('spcaReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, $state, $stateParams, $q) {

    $scope.spcaReport = {
        id : '',
        text : '',
        vesselName : '',
        vesselCode : '',
        voyageNo : '',
        inActiveVesselCode : '',
        inActiveVesselName : ''

    };
    
    $scope.rowCollection = [];
    // Add
    $scope.add = function() {
        $state.go('app.commercial.spca.vesselinformation.add', {
            isedit : false
        });
    };
    $scope.edit = function(vesselInfoId) {
        $state.go('app.commercial.spca.vesselinformation.edit', {
            vesselInfoId : vesselInfoId,
            isedit : true
        });
    };

    $scope.$watch('spcaReport.vesselCode', function(newValue, oldValue) {
        $scope.voyageList = [];
        $scope.spcaReport.inActiveVesselCode = '';
        if (newValue != '') {
            $scope.getVoyage($scope.spcaReport.vesselCode);
        } else {
            $scope.spcaReport.voyageNo = '';
        }
    });
    $scope.$watch('spcaReport.inActiveVesselCode', function(newValue, oldValue) {
        $scope.voyageList = [];
        $scope.spcaReport.vesselCode = '';
        if (newValue != '') {
            $scope.getVoyage($scope.spcaReport.inActiveVesselCode);
        } else {
            $scope.spcaReport.voyageNo = '';
        }
    });

    $scope.getVessel = function() {
        $http.get('app/commonUtility/getVessel').success(function(data) {
            $scope.vesselList = data;
        }).error(function(data) {
        });
    }
    $scope.getVessel();
    $scope.getInActiveVessel = function() {
        $http.get('app/spcareport/getInActiveVessel').success(function(data) {
            $scope.inActiveVesselList = data;
        }).error(function(data) {
        });
        // return vesselList.promise;
    }
    $scope.getInActiveVessel();
    $scope.getVoyage = function(vesselId) {
         $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
            $scope.voyageList = data;
        }).error(function(data) {
        });
    };

    $scope.exportSpca = function(spcaReport) {
        if ($scope.spcaReport.voyageNo == undefined || $scope.spcaReport.voyageNo == null || $scope.spcaReport.voyageNo == "") {
            logger.logError("Select voyage ");
        } else {
            $http.post('app/spcareport/exportSPCA', $scope.spcaReport).success(function(data) {
                if (data.success) {
                    $('#btnRowDivId').append('<a id="spcareportlink" stype="display:block" href="filePath/SPCA.xlsx" download="SPCA.xlsx"></a>');
                    $("#spcareportlink").bind('click', function() {
                    });
                    $('#spcareportlink').simulateClick('click');

                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
            });

        }
    };
    $scope.exportSpcaReport = function() {
        $http.post('app/spcareport/exportExcelSPCAReport', $scope.spcaReport).success(function(data) {
            if (data.success) {
                $('#btnRowDivId').append('<a id="spcareportlink" stype="display:block" href="filePath/SPCAReprt.xls" download="SPCAReprt.xls"></a>');
                $("#spcareportlink").bind('click', function() {
                });
                $('#spcareportlink').simulateClick('click');

            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
        });
    };
    $scope.exportSpcaAvgReport = function() {
        $http.post('app/spcareport/exportExcelSPCAAverageReport', $scope.spcaReport).success(function(data) {
            if (data.success) {
                $('#btnRowDivId').append('<a id="spcareportavglink" stype="display:block" href="filePath/SPCAReprtAvg.xls" download="SPCAReprtAvg.xls"></a>');
                $("#spcareportavglink").bind('click', function() {
                });
                $('#spcareportavglink').simulateClick('click');

            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
        });
    };
    
    $scope.exportSpcaNoonReport = function() {
        $http.post('app/spcareport/exportExcelNoonReport', $scope.spcaReport).success(function(data) {
            if (data.success) {
                $('#btnRowDivId').append('<a id="spcareportavglink" stype="display:block" href="filePath/NoonReport.xlsx" download="NoonReport.xlsx"></a>');
                $("#spcareportavglink").bind('click', function() {
                });
                $('#spcareportavglink').simulateClick('click');

            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
        });
    };
    
    $scope.cancel = function() {
        $location.path("/spcareport/search");
    };
    $scope.reset = function() {
        $scope.spcaReport.vesselCode = ''
        $scope.spcaReport.inActiveVesselCode = ''
        $scope.spcaReport.voyageNo = '';
        $scope.rowCollection = [];
    }

    $scope.onSearch = function($item) {
        $scope.rowCollection = [];
        if (($scope.spcaReport.vesselCode == null || $scope.spcaReport.vesselCode == "") && ($scope.spcaReport.inActiveVesselCode == null || $scope.spcaReport.inActiveVesselCode == '')) {
            logger.logError("Select Vessel ");
        } else if ($scope.spcaReport.voyageNo == null || $scope.spcaReport.voyageNo == "") {
            logger.logError("Select Voyage ");
        } else {
            var voyage = $scope.spcaReport.voyageNo;
            $http.post('app/spcareport/search', voyage).success(function(datas) {
                if (datas.success == true) {
                    $scope.pushTranslationListUtil(datas.lSpcaReportBeanDtl);
                } else {
                    $scope.showEmptyLabel = true;
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
            });
        }

    };
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data);
        }
    };

    $scope.editRowBtn = function(type,id) {
        if(type == 'Arr')
            $location.url('/spcareport/addArr?arrId=' + id);
        else
            $location.url('/spcareport/addDept?deptId=' + id);
    }
    
    $scope.deleteRow = function(id, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/spcareport/delete';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete !");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete !");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.addData = function() {
        $location.path("/spcareport/add");
    };

    $scope.addArrData = function() {
        $location.path("/spcareport/addArr");
    };

    $scope.addDeptData = function() {
        $location.path("/spcareport/addDept");
    };

});

$.fn.simulateClick = function() {
    return this.each(function() {
        if ('createEvent' in document) {
            var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
            evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
            this.dispatchEvent(evt);
        } else {
            this.click(); // IE
        }
    });
}

app.controller('spcaDetailEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams) {

    $scope.edit = true;
    
    $scope.spcaReport = {
        id : $stateParams.id,
        schDateTime : new Date(),
        vessel : '',
        voyageNo : '',
        reportType : '',
        eospDeptDatetime : '',
        arrivalPort : '',
        country : '',
        distanceCover : '',
        gmt : '',
        bunkerFO : '',
        bunkerGO : '',
        eospFoDeptRob : '',
        eospGoDeptRob : '',
        windForce : '',
        seaCondition : '',
        reeferA : '',
        reeferD : '',
        reeferL : '',
        reeferT : '',
        dwtOnSailing : '',
        ballastOnBoard : '',
        CragoWeightONBoard : '',
        cargoWeightL : '',
        undescCargo : '',
        status : '',
        eospDraftFwd : '',
        eospDraftAft : '',
        deptDraftFwd : '',
        deptDraftAft : ''
    };
    $scope.reportTypeList = [];

    $scope.cancel = function() {
        $location.path("/spcareport/search");
    }

    $scope.countryList = [];
    $scope.reportTypeList = [ 'Dept', 'Arr' ];
    // $scope.countryList = [ 'BAHRAIN', 'IRAQ', 'KUWAIT', 'QATAR', 'SOMALIYA',
    // 'SOUTH AFRICA', 'UNITED ARAB EMIRATES', 'OMAN', 'SAUDI ARABIA', 'INDIA',
    // 'SRILANKA', 'PAKISTAN', 'THAILAND' ];

    var id = $stateParams.id;
    debugger;
    $scope.getDropdownvalue = function() {

        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;

            $http.get('app/commonUtility/getPortList').success(function(datas) {
                $scope.portList = datas;

                $http.get('app/commonUtility/getCountryList').success(function(datas) {
                    $scope.countryList = datas;

                    var id = $stateParams.id;

                    $http.post('app/spcareport/editDetails', $stateParams.id).success(function(datas) {
                        $scope.isEdit = true;
                        $scope.spcaReport = datas.lSpcaReportBeanDtl[0];
                        console.log($scope.spcaReport);

                    }).error(function(data) {

                    });
                }).error(function(datas) {
                });
            }).error(function(datas) {
            });
        }).error(function(datas) {
        });

    }

    $scope.getDropdownvalue();

    $scope.onSubmit = function(spcaReport) {

        console.log($scope.spcaReport)

        $http.post('app/spcareport/update', $scope.spcaReport).success(function(datas) {
            debugger;
            if (datas.success == true) {
                logger.logSuccess("Data Updated Successfully");
                $location.path("/spcareport/search");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.onSave = function(spcaReport) {
        debugger;
        console.log($scope.spcaReport)

        $http.post('app/spcareport/save', $scope.spcaReport).success(function(datas) {
            debugger;
            if (datas.success == true) {
                logger.logSuccess("Record saved Successfully");
                $location.path("/spcareport/search");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

});

app.controller('spcaDetailAddArrCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, toaster, utilsService, validationService, $stateParams) {

    $scope.arrEdit = false;
    
    var currentDate = new Date();
    currentDate = ('0' + currentDate.getDate()).slice(-2)+"/"+('0' + currentDate.getMonth()).slice(-2)+"/"+currentDate.getFullYear()
    +" "+('0' + currentDate.getHours()).slice(-2)+":"+('0' + currentDate.getMinutes()).slice(-2);
    
    $scope.spcaReport = {
        id : $stateParams.id,
        vessel : '',
        voyageNo : '',
        direction : '',
        arrivalPort : '',
        eosp : currentDate,
        distanceCoveredPilot : '',
        timetakenPilot : '',
        hfoRob : '',
        mgoRob : '',
        hfoConsump : '',
        mgoConsump : '',
        pilotBoardDateTime : currentDate,
        hFoRobPilotBoard : '',
        hGoRobPilotBoard : '',
        seaCondition : '',
        pilotArrivalBerth : currentDate,
        hfoRobArrivalBerth : '',
        hgoRobArrivalBerth : '',
        drafAft : '',
        draftFwd : '',
        averageSpeed : '',
        rpm : '',
        pitch : '',
        slip : '',
        windDirection : '',
        windForce : '',
        seaCondition : '',
        country : '',
        gmt : currentDate,
        errorMsg : '',
        spcaError : false
    };
    $scope.reportTypeList = [];

    $scope.cancel = function() {
        $location.path("/spcareport/search");
    }
    
    $scope.countryList = [];
    $http.get('app/commonUtility/getCountryList').success(function(datas) {
        $scope.countryList = datas;
    }).error(function(datas) {
    });

    $scope.getDropdownvalue = function() {
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
            $http.get('app/commonUtility/getPortList').success(function(datas) {
                $scope.portList = datas;
                var id = $stateParams.id;
                $http.post('app/spcareport/editDetails', $stateParams.id).success(function(datas) {
                    $scope.isEdit = true;
                    $scope.spcaReport = datas.lSpcaReportBeanDtl[0];
                }).error(function(data) {

                });
            }).error(function(datas) {
            });
        }).error(function(datas) {
        });

    }
    $scope.getDropdownvalue();
    
    $scope.voyageList = [];
    $scope.$watch('spcaReport.vessel', function(newValue, oldValue) {
        $scope.voyageList = [];
        if(newValue != ''){
            $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(data) {
                $scope.voyageList = data;
             });
        }
    });

    var arrId = $location.search().arrId;
    if(arrId != '' && arrId != undefined){
        $scope.arrEdit = true;
        var type = 'Arr';
        $http.post('app/spcareport/editArrOrDep?Id=' + arrId + '&type=' + type).success(function(datas) {
            $scope.spcaReport = datas;
        }).error(function(data) {

        });
    }
    
    var ArrId = $location.search().ArrId;
    if(ArrId != '' && ArrId != undefined){
        $scope.arrEdit = true;
        $scope.spcaReport.spcaError = true;
        var type = 'Arr';
        $http.post('app/spcareport/editArrOrDepForInvalid?Id=' + ArrId + '&type=' + type).success(function(datas) {
            $scope.spcaReport = datas;
        }).error(function(data) {

        });
    }
    
    $scope.update = function(spcaReportForm) {
        if (new validationService().checkFormValidity($scope.spcaReportForm)) {
            $http.post('app/spcareport/updateArr', $scope.spcaReport).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Data Updated Successfully");
                    if($scope.spcaReport.spcaError == true)
                        $location.path("/spcaerrorreport/list");
                    else
                        $location.path("/spcareport/search");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.spcaReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }

    $scope.submitArr = function(spcaReportForm) {
        $('#addBtn,#updateBtn').attr('disabled', true);
        if (new validationService().checkFormValidity($scope.spcaReportForm)) {
            $scope.saveArr(spcaReportForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.spcaReportForm.$validationSummary), 5500, 'trustedHtml');
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    };

    $scope.saveArr = function(spcaReport) {
        $http.post('app/spcareport/saveArr', $scope.spcaReport).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Record saved Successfully");
                $location.path("/spcareport/search");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

});

app.controller('spcaDetailAddDeptCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, toaster, utilsService, validationService, $stateParams) {

    $scope.deptEdit = false;
    
    var currentDate = new Date();
    currentDate = ('0' + currentDate.getDate()).slice(-2)+"/"+('0' + currentDate.getMonth()).slice(-2)+"/"+currentDate.getFullYear()
    +" "+('0' + currentDate.getHours()).slice(-2)+":"+('0' + currentDate.getMinutes()).slice(-2);
    
    $scope.spcaReport = {
        id : $stateParams.id,
        vessel : '',
        voyageNo : '',
        direction : '',
        arrivalPort : '',
        completedCargoOps : currentDate,
        fuelConsumedDuringPortStay : '',
        bunkerSuppliedHfo : '',
        bunkerSuppliedMgo : '',
        pob : currentDate,
        pobRobFo : '',
        pobRobGo : '',
        unberth : currentDate,
        unberthedRobFo : '',
        unberthedRobGo : '',
        bospTime : currentDate,
        bospHfoRob : '',
        bospMgoRob : '',
        nextPort : '',
        distnceToGo : '',
        draftFwd : '',
        draftAft : '',
        dwtOnSailing : '',
        ballastOnBoard : '',
        CragoWeightONBoard : '',
        cargoWeightL : '',
        aveperTeu : '',
        cargoWeightT : '',
        reeferL : '',
        reeferD : '',
        reeferT : '',
        reeferL : '',
        undescCargo : '',
        noOfTugsUnberthing : '',
        noOfHoursUnberthing : '',
        steveDoreDamage : '',
        hatchCoverMoves : '',
        economicalSpeed : '',
        npETA : currentDate,
        stabilityGm : '',
        stabilityBm : '',
        stabilityTm : '',
        country : '',
        gmt : currentDate,
        errorMsg : '',
        spcaError : false
    };
    $scope.reportTypeList = [];

    $scope.cancel = function() {
        $location.path("/spcareport/search");
    }
    
    $scope.countryList = [];
    $http.get('app/commonUtility/getCountryList').success(function(datas) {
        $scope.countryList = datas;
    }).error(function(datas) {
    });

    $scope.getDropdownvalue = function() {
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
            $http.get('app/commonUtility/getPortList').success(function(datas) {
                $scope.portList = datas;
                var id = $stateParams.id;
                $http.post('app/spcareport/editDetails', $stateParams.id).success(function(datas) {
                    $scope.isEdit = true;
                    $scope.spcaReport = datas.lSpcaReportBeanDtl[0];
                }).error(function(data) {

                });
            }).error(function(datas) {
            });
        }).error(function(datas) {
        });

    }
    $scope.getDropdownvalue();
    
    $scope.voyageList = [];
    $scope.$watch('spcaReport.vessel', function(newValue, oldValue) {
        $scope.voyageList = [];
        if(newValue != ''){
            $http.post('app/spcareport/getVoyageByVessel', newValue).success(function(data) {
                $scope.voyageList = data.voyageList;
             });
        }
    });

    $scope.onSubmitDept = function(spcaReport) {
        $http.post('app/spcareport/update', $scope.spcaReport).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Data Updated Successfully");
                $location.path("/spcareport/search");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.submitDept = function(spcaReportForm) {
        $('#addBtn,#updateBtn').attr('disabled', true);
        if (new validationService().checkFormValidity($scope.spcaReportForm)) {
            $scope.saveDept(spcaReportForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.spcaReportForm.$validationSummary), 5500, 'trustedHtml');
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    };

    $scope.saveDept = function(spcaReport) {
         $http.post('app/spcareport/saveDept', $scope.spcaReport).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Record saved Successfully");
                $location.path("/spcareport/search");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    var deptId = $location.search().deptId;
    if(deptId != '' && deptId != undefined){
        $scope.deptEdit = true;
        var type = 'Dept';
        $http.post('app/spcareport/editArrOrDep?Id=' + deptId + '&type=' + type).success(function(datas) {
            $scope.spcaReport = datas;
        }).error(function(data) {

        });
    }
    
    var DeptId = $location.search().DeptId;
    if(DeptId != '' && DeptId != undefined){
        $scope.deptEdit = true;
        $scope.spcaReport.spcaError = true;
        var type = 'Dept';
        $http.post('app/spcareport/editArrOrDepForInvalid?Id=' + DeptId + '&type=' + type).success(function(datas) {
            console.log("$$$$$$$$$$$$$")
            console.log(datas)
            $scope.spcaReport = datas;
            $scope.spcaReport.spcaError = true;
        }).error(function(data) {

        });
    }
    
    $scope.update = function(spcaReportForm) {
        if (new validationService().checkFormValidity($scope.spcaReportForm)) {
            $http.post('app/spcareport/updateDept', $scope.spcaReport).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Data Updated Successfully");
                    if($scope.spcaReport.spcaError == true)
                        $location.path("/spcaerrorreport/list");
                    else
                        $location.path("/spcareport/search");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.spcaReportForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    

});
