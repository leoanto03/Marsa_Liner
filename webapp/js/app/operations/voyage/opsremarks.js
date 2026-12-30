'use strict';
app.factory('ACTUALVOYAGE', function($http, $q, logger) {
    var ACTUALVOYAGE = new Object();
    ACTUALVOYAGE.getActualVoyageList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyageList', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);

            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }

    ACTUALVOYAGE.getActualVoyagefilterList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyagefilterList', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }

    ACTUALVOYAGE.getActualVoyageViewList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyageViewList1', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    return ACTUALVOYAGE;

})
app.controller('actualVoyageCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGE, $state, sharedProperties,finalLoadingSummaryService) {
    $scope.voyageList = [];
    $scope.serviceList = [];
    $scope.actualVoyageList = [];
    $scope.rowCollection = [];
    $scope.voyageHeader = {
        voyageId : '',
        actualStartDate : '',
        actualEndDate : '',
        vessel:'',
        service:'',
        activity:'',
        companyLocation:''   
        
    };
    $scope.getActualVoyageList = function() {/*
        $scope.tempList = ACTUALVOYAGE.getActualVoyageList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            $scope.actualVoyageList = data.actualVoyageList;
            $scope.voyageList = data.voyageList;
            console.log($scope.actualVoyageList)
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.actualVoyageList);
            
          //forloop date time split
            for(var i =0;i<data.actualVoyageList.length;i++){
                var dateSplitted = data.actualVoyageList[i].actualStartDate.split(" ");
                var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                console.log(dateSplitted +" : " +ms)
                data.actualVoyageList[i].vesselName1=ms;
                
            }
            
            //export to excel
            
           
            
            
            
              //forloop date time split
              for(var i =0;i<data.actualVoyageList.length;i++){
                  var dateSplitted = data.actualVoyageList[i].actualEndDate.split(" ");
                  var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                  var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                  console.log(dateSplitted +" : " +ms)
                  data.actualVoyageList[i].voyageId1=ms;
                  
              }
        })
    */}
    $scope.getVesselList = function() {
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist=data.vesselList;
            $scope.vesselist  =data.vesselList;
        });
        
        $http.post('app/commonUtility/getSectorList').success(function(data) {
            debugger;
            $scope.serviceList  =data;
        });
    };
    
    $scope.$watch('voyageHeader.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue);
            $scope.voyageId = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyageId = '';
            $scope.voyageHeader.voyageId = ''
        }
    });
    $scope.$watch('vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        } else {
            $scope.voyageId = '';
            $scope.voyageHeader.voyageId = ''
        }
    });

    $scope.getVesselList();
    $scope.getVoyage = function(vesselCode) {
        finalLoadingSummaryService.voyageList(vesselCode).then(function(result) {
           $scope.voyageList = result.data;
        });
        
    }
    $scope.$watch('voyageHeader.voyageId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue);
            $scope.getfetchingActivityService(newValue);
        } else {
            $scope.vessel = '';
            $scope.voyageHeader.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    $scope.getActualVoyageListFiltr = function() {
        $scope.tempList = ACTUALVOYAGE.getActualVoyagefilterList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            $scope.actualVoyageList = data.actualVoyageList;
            //$scope.voyageList = data.voyageList;
            console.log($scope.actualVoyageList)
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.actualVoyageList);
        })
    }
    $scope.getfetchingActivityService=function(voyageCode){
        var url='app/finalloadingsummary/fetchingActivityService?voyageCode='+voyageCode;
        $http.post(url).success(function(result) {
            if (result) {
                $scope.voyageHeader.service =result.objflsBean.servicecode;
                $scope.voyageHeader.activity =result.objflsBean.activity;
                $scope.voyageHeader.companyLocation =result.objflsBean.companyLocation;
                
                
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };
    $scope.getVessel = function(voyageCode) {
        finalLoadingSummaryService.vessel(voyageCode).then(function(result) {
           $scope.vessel = result.data[0].id;
        });
    }
    $scope.viewVoyage = function(objVoyage) {
        console.log(objVoyage);
        $location.url('operations/voyage/opsremarks/view?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);
    }

    $scope.getActualVoyageList();

    $scope.searchActualVoyage = function() {
        $scope.getActualVoyageListFiltr();
    }
    
    
    // excel export //
    
    $scope.exportData = function() {
        
        if($scope.voyageHeader.voyageId != null && $scope.voyageHeader.voyageId != '' && $scope.voyageHeader.voyageId != undefined){
            
           // if($scope.voyageHeader.arrivalDate != null && $scope.voyageHeader.arrivalDate != '' && $scope.voyageHeader.arrivalDate != undefined){
                
                /*if(data.actualVoyageDtlList[0]){
                    logger.logError(data.errorMessage);
                }*/
                
                $http.post('voyage/actualVoyage/exportExcel',  $scope.voyageHeader).success(function(data) {
                    if (data.success == true) {
                        logger.logSuccess("Report Export successfully!");
                        $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/OPS_Remarks.xlsx" download="OPS_Remarks.xlsx"></a>');
                        $("#tbExcelExport").bind('click', function() {
                         });
                         $('#tbExcelExport').simulateClick('click');
                    }
                    /*else if(data.success == false){
                        logger.logError("Actual Window Date is not matched with Voyage's First Port. Please select the Actual Window date for Voyage's First Port");
                    }*/
                    else {
                        logger.logError(data.errorMessage);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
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
            
           /* }else{
                
                logger.logError("Please Select Arrival Date..");
            }*/
        }else{
            
            $http.post('voyage/actualVoyage/exportExcel',  $scope.voyageHeader).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Export successfully!");
                    $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/OPS_Remarks.xlsx" download="OPS_Remarks.xlsx"></a>');
                    $("#tbExcelExport").bind('click', function() {
                     });
                     $('#tbExcelExport').simulateClick('click');
                } /*else if(data.success == false){
                    logger.logError("Actual Window Date is not matched with Voyage's First Port. Please select the Actual Window date for Voyage's First Port");
                }*/else {
                    logger.logError(data.errorMessage);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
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
        
        }
        
    }
    
    
    
    //Actual Window new report start //
    
$scope.exportData1 = function() {
        
        if($scope.voyageHeader.voyageId != null && $scope.voyageHeader.voyageId != '' && $scope.voyageHeader.voyageId != undefined){
            
            if($scope.voyageHeader.arrivalDate != null && $scope.voyageHeader.arrivalDate != '' && $scope.voyageHeader.arrivalDate != undefined){
                
                /*if(data.actualVoyageDtlList[0]){
                    logger.logError(data.errorMessage);
                }*/
                
                $http.post('voyage/actualVoyage/actualWindowExportExcel',  $scope.voyageHeader).success(function(data) {
                    if (data.success == true) {
                        logger.logSuccess("Report Export successfully!");
                        $('#exportXl1').append('<a id="tbExcelExport1" stype="display:none" href="filePath/Actual_Window_Report.xlsx" download="Actual_Window_Report.xlsx"></a>');
                        $("#tbExcelExport1").bind('click', function() {
                         });
                         $('#tbExcelExport1').simulateClick('click');
                    }
                    /*else if(data.success == false){
                        logger.logError("Actual Window Date is not matched with Voyage's First Port. Please select the Actual Window date for Voyage's First Port");
                    }*/
                    else {
                        logger.logError(data.errorMessage);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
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
            
            }else{
                
                logger.logError("Please Select Arrival Date to download Sector based Actual Window Report");
            }
        }else{
            
            $http.post('voyage/actualVoyage/actualWindowExportExcel',  $scope.voyageHeader).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Export successfully!");
                    $('#exportXl1').append('<a id="tbExcelExport1" stype="display:none" href="filePath/Actual_Window_Report.xlsx" download="Actual_Window_Report.xlsx"></a>');
                    $("#tbExcelExport1").bind('click', function() {
                     });
                     $('#tbExcelExport1').simulateClick('click');
                } /*else if(data.success == false){
                    logger.logError("Actual Window Date is not matched with Voyage's First Port. Please select the Actual Window date for Voyage's First Port");
                }*/else {
                    logger.logError(data.errorMessage);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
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
        
        }
        
    }
    //Actual Window new report end //
    
});
app.controller('actualVoyageViewCtrl', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGE, $state, sharedProperties) {
    $scope.viewRowCollection = [];
    $scope.actualVoyageDtlList = [];
    $scope.voyageHeader = {
        vesselCode : '',
        voyageId : '',
        actualStartDate : '',
        actualEndDate : '',
        activityType : '',
        serviceName : '',
        totalPortTime : '',
        totalSteamingTime : '',
        totalVoyageTime : '',
        vesselName : '',
        arrivalDate :''

    };
    $scope.feedbackData = {
        booking : '',
        bookingratingCode : '',
        planning : '',
        planningratingCode : '',
        operation : '',
        operationratingCode : '',
        trade : '',
        traderatingCode : '',
        transhipment : '',
        transhipmentratingCode : '',
        bunkerratingCode : '',
        bunker : '',
        agentratingCode:'',
        agent :'',
        voyage:''
    };

    $scope.completionDateObj = {
        voyageId : '',
        completionDate : '',
        completionStatus : ''
    }
    $scope.totalPortTime = 0;
    $scope.totalSteamingTime = 0;
    $scope.totalVoyageTime = 0;
    $scope.getActualVoyageViewList = function(obj) {
        $scope.tempList = ACTUALVOYAGE.getActualVoyageViewList(obj);
        $scope.tempList.then(function(data) {
            $scope.viewRowCollection = [];
            console.log(data)
            $scope.voyageHeader = data.actualVoyageHdrList[0];
            $scope.userid = data.userid;
            $scope.actualVoyageDtlList = data.actualVoyageDtlList;
            $scope.completionDateObj = data.completionDateBean;
            $scope.viewRowCollection = $scope.viewRowCollection.concat($scope.actualVoyageDtlList);
            $scope.timeCalculation($scope.actualVoyageDtlList);
            $scope.averageSpeed = Math.round(data.averageSpeed * 10) / 10;
            if ($scope.completionDateObj.completionStatus == 'Close' || $scope.completionDateObj.completionStatus == 'Draft' ) {
                $('#close_voyage_btn').hide();
            } else {
                $('#close_voyage_btn').show();
            }
        })
    }
    if ($location.search().voyageId != undefined && $location.search().voyageId != '') {
        var obj = {
            'voyageId' : $location.search().voyageId,
            'vesselCode' : $location.search().vesselCode
        }
        $scope.getActualVoyageViewList(obj);
    }
    if ($location.search().vesselName != undefined) {
        $scope.voyageHeader.vesselName = $location.search().vesselName;
    }

    $scope.timeCalculation = function(actualVoyageDtlList) {
        var totalPortTime;
        var totalSteamingTime;
        var totVoyageTime;
        var totPortHour = 0;
        var totPortMin = 0;
        var totSteamingHour = 0;
        var totSteamingMin = 0;

        for ( var index in actualVoyageDtlList) {
            var portHour = actualVoyageDtlList[index].portStayHour
            var portContHour = actualVoyageDtlList[index].portStayContHour;
            var portMin = actualVoyageDtlList[index].portStayMin;
            var steamingHour = actualVoyageDtlList[index].steamingHour;
            var steamingContHour = actualVoyageDtlList[index].steamingContHour;
            var steamingMin = actualVoyageDtlList[index].steamingMin;
            if (portHour != null && portHour != '')
                totPortHour += parseInt(portHour);
            if (portContHour != null && portContHour != '')
                totPortHour += parseInt(portContHour);
            if (portMin != null && portMin != '')
                totPortMin += parseInt(portMin);
            if (steamingHour != null && steamingHour != '')
                totSteamingHour += parseInt(steamingHour);
            if (steamingContHour != null && steamingContHour != '')
                totSteamingHour += parseInt(steamingContHour);
            if (steamingMin != null && steamingMin != '')
                totSteamingMin += parseInt(steamingMin);
        }
        if (totPortMin > 60) {
            totPortHour += parseInt(totPortMin) / 60;
            totPortMin = parseInt(totPortMin) % 60;
        }
        if (totSteamingMin > 60) {
            totSteamingHour += parseInt(totSteamingMin) / 60;
            totSteamingMin = parseInt(totSteamingMin) % 60;
        }
        var totVoyageDays = 0;
        var totVoyageHours = 0;
        var totVoyageMins = 0;
        if (totPortHour > 0 || totSteamingHour > 0) {
            totVoyageDays = (parseInt(totPortHour) + parseInt(totSteamingHour)) / 24;
            totVoyageHours = (parseInt(totPortHour) + parseInt(totSteamingHour)) % 24;
            totVoyageMins = parseInt(totPortMin) + parseInt(totSteamingMin);
            if (totVoyageMins > 60) {
                totVoyageHours += parseInt(totVoyageMins) / 60;
                totVoyageMins = parseInt(totVoyageMins) % 60;
            }
        }
        $scope.totalPortTime = parseInt(totPortHour) + " Hrs " + parseInt(totPortMin) + " Mins";
        $scope.totalSteamingTime = parseInt(totSteamingHour) + " Hrs " + parseInt(totSteamingMin) + " Mins";
        $scope.totalVoyageTime = parseInt(totVoyageDays) + " Days " + parseInt(totVoyageHours) + " Hours " + parseInt(totVoyageMins) + " Mins";
        $scope.voyageHeader.totalPortTime = $scope.totalPortTime;
        $scope.voyageHeader.totalSteamingTime = $scope.totalSteamingTime;
        $scope.voyageHeader.totalVoyageTime = $scope.totalVoyageTime;
    }

    $scope.cancel = function() {
        $location.path('operations/voyage/opsremarks');
    }

   /* $scope.closeVoyage = function(objVoyage) {
        console.log(objVoyage);
        $location.url('operations/voyage/actualVoyage/add?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);

    }*/
    
    $scope.ratingList = [ {
        'ratingCode' : '1',
        'ratingName' : '1'
    }, {
        'ratingCode' : '2',
        'ratingName' : '2'
    }, {
        'ratingCode' : '3',
        'ratingName' : '3'
    }, {
        'ratingCode' : '4',
        'ratingName' : '4'
    }, {
        'ratingCode' : '5',
        'ratingName' : '5'
    },

    /* {'documentTypeCode': 'AR', 'documentTypeName': 'AR'}, */

    ];
    
   /* $scope.planratingList = [ {
        'planningratingCode' : 1,
        'planningratingName' : 1
    }, {
        'planningratingCode' : 2,
        'planningratingName' : 2
    }, {
        'planningratingCode' : 3,
        'planningratingName' : 3
    }, {
        'planningratingCode' : 4,
        'planningratingName' : 4
    }, {
        'planningratingCode' : 5,
        'planningratingName' : 5
    },

     {'documentTypeCode': 'AR', 'documentTypeName': 'AR'}, 

    ];*/
    
    $scope.reviewVoyage = function(objVoyage) {
        console.log(objVoyage);
        $http.get('voyage/actualVoyage/getvoyagecount?voyageId=' + objVoyage.voyageId).success(function(data) {
            console.log(data);
            if(data.voyagecount == 0){
                $location.url('operations/voyage/actualVoyage/add?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);

            }else{
                $location.url('operations/voyage/actualVoyage/edit?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);

            }
        }).error(function(data) {
        });

    }

    var voyageId = $location.search().voyageId;
   
    $http.get('voyage/actualVoyage/getEditList?voyageId=' + voyageId).success(function(data) {
        console.log(data);
        $scope.feedbackData = data
        $scope.feedbackData.bookingratingCode=data.bookingratingCode.toString();
        $scope.feedbackData.planningratingCode=data.planningratingCode.toString();
        $scope.feedbackData.traderatingCode=data.traderatingCode.toString();
        $scope.feedbackData.operationratingCode=data.operationratingCode.toString();
        $scope.feedbackData.bunkerratingCode=data.bunkerratingCode.toString();
        $scope.feedbackData.agentratingCode=data.agentratingCode.toString();
        $scope.feedbackData.transhipmentratingCode=data.transhipmentratingCode.toString();

        
        $scope.feedbackData.booking = data.emp_name;
        $scope.feedbackData.voyage = voyageId;
    }).error(function(data) {
    });

    
    
    $http.get('voyage/actualVoyage/getbookingList?voyageId=' + voyageId).success(function(data) {
        console.log(data.emp_name);
        $scope.feedbackData.booking = data.emp_name;
        $scope.feedbackData.voyage = voyageId;
    }).error(function(data) {
    });

    $http.get('app/agent/agentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.agentList = data;

        }

    })

    $http.get('voyage/actualVoyage/getdropdownList').success(function(datas) {
        console.log(datas);
        $scope.planninglist = datas.planninglist;
        $scope.operationlist = datas.operationlist;
        $scope.bunkerlist = datas.commericallist;
        $scope.transhipmentlist = datas.transhipmentlist;

        $scope.tradelist = datas.tradelist;

    }).error(function(datas) {
    });

    

    /*
     * $scope.closeVoyage = function(){ var
     * voyageId=$scope.completionDateObj.voyageId;
     * if($scope.completionDateObj.completionDate == '') {
     * logger.logError('Please select completion time') }else{
     * $scope.completionDateObj.voyageId= $scope.voyageHeader.voyageId;
     * 
     * var myURL = 'voyage/actualVoyage/closeVoyage'; $http({ method : 'post',
     * url : myURL, data : $scope.completionDateObj, }).success(function(data) {
     * if (data == true) { logger.logSuccess("Voyage Closed Successfully");
     * $location.path('operations/voyage/actualVoyage'); } else {
     * logger.logError("Error in Delete Voyage!"); } }).error(function(data) {
     * logger.logSuccess("Error in Delete Voyagee!"); }); } }
     */
    /*
     * $scope.$watch('completionDateObj.completionDate',function(newValue,oldValue){
     * var from = oldValue; from=$scope.changeDateFormat(from); var
     * to=$scope.changeDateFormat(newValue); if (to < from) {
     * logger.logError("date should be greater than completiont Date");
     * $scope.completionDateObj.completionDate=oldValue; }
     * 
     * });
     */

    $scope.closeVoyage = function(){
        var voyageId=$scope.completionDateObj.voyageId;
        if($scope.completionDateObj.completionDate == '') {
            logger.logError('Please select completion time')
        }else{
            $scope.completionDateObj.voyageId= $scope.voyageHeader.voyageId;
       
            var myURL = 'voyage/actualVoyage/closeVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : $scope.completionDateObj,
            }).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Voyage Closed Successfully");
                    $location.path('operations/voyage/actualVoyage');
                } else {
                    logger.logError("Error in Delete Voyage!");
                }
            }).error(function(data) {
                logger.logError("Error in Delete Voyagee!");
            });
        
      }
    }
    
    
    
    $scope.saveFeedback = function() {
        $http.post('voyage/actualVoyage/save', $scope.feedbackData).success(function(result) {
            if(result.success){
                logger.logSuccess("Saved Succesfully!");
                $scope.closeVoyageAfter();
            }else{
                logger.logError("Error in save please try again");   
            }
        });
    }

    $scope.cancelfeedback =  function(){
    $location.path('operations/voyage/opsremarks');
    }
    $scope.changeDateFormat = function(dateStr) {
        var dateTime = '';
        var time = '';
        var date = '';
        if (dateStr != '') {
            dateTime = dateStr.split(' ');
            time = dateTime[1].split(':')
            date = dateTime[0].split("/");
            return new Date(date[2], date[1] - 1, date[0], time[0], time[1]);
        }
    }

    
    $scope.save = function(detail,header){
        

        $scope.feedbackDataDtl = {
                vesselName1 :'',
                voyageId1:''
               
        }
        
        $scope.detailVal = {
                portSequence:'',
                 fromPort : '',
                 portStayHour: '',
                 portStayMin : '',
                 portStayContHour : '',
                 steamingHour: '',
                 steamingMin : '',
                 steamingContHour: '',
                 toPort: '',
                 speed : '',
                 distance : '',
                 actualArrival : '',
                 actualBerthing : '',
                 portstayCount: '',
                 actualDeparture : '',
                 remarks: '',
                 portSequence : '',
                actualBerthing : ''
        }
        
        $scope.feedbackDataDtl.opsdetailsList = [];
        $scope.opsDetailsList1 = [];

        $scope.feedbackDataDtl.vesselName1 =  header.vesselCode;
        $scope.feedbackDataDtl.voyageId1 =  header.voyageId;
        
        $scope.detailVal.vesselName1 =  header.vesselCode;
        $scope.detailVal.voyageId1 =  header.voyageId;
        
        
        angular.forEach(detail, function(row, index) {

            $scope.detailVal = {
                    portSequence:'',
                     fromPort : '',
                     portStayHour: '',
                     portStayMin : '',
                     portStayContHour : '',
                     steamingHour: '',
                     steamingMin : '',
                     steamingContHour: '',
                     toPort: '',
                     speed : '',
                     distance : '',
                     actualArrival : '',
                     actualBerthing : '',
                     portstayCount: '',
                     actualDeparture : '',
                     remarks: '',
                     portSequence : '',
                    actualBerthing : ''
            }
            $scope.detailVal.portSequence= row.portSequence;
            $scope.detailVal.fromPort = row.fromPort;
            $scope.detailVal.portStayHour = row.portStayHour;
            $scope.detailVal.portStayMin = row.portStayMin;
            $scope.detailVal.portStayContHour = row.portStayContHour;
            $scope.detailVal.steamingHour = row.steamingHour;
            $scope.detailVal.steamingMin = row.steamingMin;
            $scope.detailVal.steamingContHour = row.steamingContHour;
            $scope.detailVal.toPort = row.toPort;
            $scope.detailVal.speed = row.speed;
            $scope.detailVal.distance = row.distance;
            $scope.detailVal.actualArrival = row.eta;
            $scope.detailVal.actualBerthing = row.berth;
            $scope.detailVal.portstayCount = row.portstayCount;
            $scope.detailVal.actualDeparture = row.etd;
            $scope.detailVal.remarks = row.remarks;
            $scope.detailVal.portSequence = row.portSequence;
//            $scope.detailVal.actualBerthing = row.actualBerthing;
            $scope.detailVal.vesselName1 =  header.vesselCode;
            $scope.detailVal.voyageId1 =  header.voyageId;
            
            $scope.opsDetailsList1.push($scope.detailVal);

            });
        
        $scope.feedbackDataDtl.opsdetailsList =  $scope.opsDetailsList1;
        $http.post('voyage/actualVoyage/saveopsremarks', $scope.feedbackDataDtl).success(function(result) {
            if(result.success){
                logger.logSuccess("Saved Succesfully!");
              //  $scope.closeVoyageAfter();
            }else{
                logger.logError("Error in save please try again");   
            }
        });
    }
    
    // excel export
    $scope.excel = function(voyageHeader, displayedCollection, totalPortTime, totalSteamingTime, totalVoyageTime) {

        console.log(totalVoyageTime);

        var objWholeData = {
            'actualVoyageHdrBean' : voyageHeader,
            'actualVoyageDtlList' : displayedCollection,
        };

        console.log("whole data");
        console.log(objWholeData);

        $http.post("voyage/actualVoyage/generateExcel", objWholeData).success(function(response) {

            $("#tbPdfExport").bind('click', function() {
                // alert('clicked');

            });
            $('#tbPdfExport').simulateClick('click');
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });

       

    }
});

app.factory('finalLoadingSummaryService',function($http){
    
    return {
        dropDownList :function(){
            return $http.get('app/loadingSummary/dropDownList').then(function(result){
                return result;
            });
        },
        voyageList :function(vesselCode){
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        vessel :function(voyageCode){
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        port : function(voyageCode){
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        }
    }
    
    
});