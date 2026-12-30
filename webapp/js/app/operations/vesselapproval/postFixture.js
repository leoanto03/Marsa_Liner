app.controller('postfixtureListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, 
        sharedProperties, $window) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.emptyObject = {};

    $scope.refresh = function() {
        $scope.getVesselApprovalListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.vesselApprovalEdit = function(vesselApprovalId) {
        
        $state.go('app.operations.postfixture.edit', {
            vesselApprovalId : vesselApprovalId
        });
    };

    $scope.getVesselApprovalListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/vesselapproval/postfixturelist?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushVesselApprovalListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushVesselApprovalListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lvesselApprovalBean)) {
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lvesselApprovalBean);
            sharedProperties.setObject($scope.emptyObject);
        }
    };

    $scope.getVesselApprovalList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getVesselApprovalListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getVesselApprovalList();

    $scope.view = function(vesselApprovalId) {
        $state.go('app.operations.postfixture.view', {
            vesselApprovalId : vesselApprovalId
        });
    }

});

app.controller('postfixtureEditCtrl', function($scope, $filter, $timeout, $rootScope, $injector, $http, $stateParams, 
        $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog, toaster, validationService, $compile,ngDialog) {
    $scope.vesselApprovalId = $stateParams.vesselApprovalId;
    $scope.vesselMasterBean = {};
     
    $scope.charterHireHDRBean = {
        currencyCode : '',
        chartererCode : '',
        lChaterHireDTLBean : [],
        onHireDate : '',
       charterHireHDRDynamicBean:[]
    };

    $scope.lVAInsuranceBean = [];
    $scope.lAllocationTypeBean = [];
    $scope.insuranceTypeList = [];
    $scope.charterList = [];
    $scope.charterNameList = [];
    $scope.currencyList = [];
    $scope.sMonths = [];
    $scope.sDays = [];
    $scope.periodTypes = [];
    $scope.minValues = [];
    $scope.maxValues = [];
    $scope.statusRA = false;
    $scope.statusA = false;
    $scope.statusP = false;
    $scope.view = true;
    
   
    
    /**
     * ng-change Min 'No of Days/Month' field
     * 
     * @param type
     */
    $scope.changeMin = function(type) {
        if (type == "D") {
            $scope.minValues = $scope.sDays;
        } else if (type == "M") {
            $scope.minValues = $scope.sMonths;
        }
    };

    $scope.CharterHire = [{
        charterHireCode : '', charterHireStmtCode : '', add_comm : '', survey : '', offhire_bunker : '',
        misc_agency : '', net_amount : '', filePath : '', fileName : ''
    }];
    /**
     * ng-change Max 'No of Days/Month' field
     * 
     * @param type
     */
    $scope.changeMax = function(type) {
        if (type == "D") {
            $scope.maxValues = $scope.sDays;
        } else if (type == "M") {
            $scope.maxValues = $scope.sMonths;
        }
    };
    
    
/*    $scope.calcDeductionamt = function(obj) {
        var total1 = parseFloat(obj.charter_Amount) + parseFloat(obj.communicationS) + parseFloat(obj.lashingS) + parseFloat(obj.victualingS) + parseFloat(obj.entertainmentS) + parseFloat(obj.other);
        var total2 = parseFloat(obj.add_comm) + parseFloat(obj.survey) + parseFloat(obj.offhire_bunker) + parseFloat(obj.misc_agency);
        //alert(total1 - total2);
        obj.gross_amount = parseFloat(total1).toFixed(2);
        obj.net_amount = (parseFloat(total1) - parseFloat(total2)).toFixed(2);
    };*/
    
    /**
     * CHARTER HIRE - multi tab functionality ******************************************************************************
     */
    
   // $scope.chStmtRowCollection = [];
   // $scope.vaInsRowCollection=[];
    
   /* $scope.chstmtobj.CharterHire = [{
        charterHireCode : '', charterHireStmtCode : '', add_comm : '', survey : '', offhire_bunker : '',
        misc_agency : '', net_amount : '', filePath : '', fileName : ''
    }]*/
    
    $scope.charterHireHDRDynamicBean = {};

    $scope.charterHireHDRDynamicBean.charterHirDynObj=[{ title : 'CH', tabNo: 'Tab 1',
            chartererCode:'', currencyCode : '',onHireDate : '', lChaterHireDTLBean : [],
            lCharterHireStmtBean:[],lVAInsuranceBean:[] }];
        
    /**
     * add Tab
     */
    $scope.addTab = function() {
        debugger;
        var len = $scope.charterHireHDRDynamicBean.charterHirDynObj.length + 1;
        var numLbl = '' + ((len > 9) ? '' : '') + String(len);
        
        $scope.charterHireHDRDynamicBean.charterHirDynObj.push({
            title : 'CH - '+numLbl+'',chartererCode:'', tabNo:'Tab '+numLbl+'', currencyCode : '',onHireDate : '',          
            lChaterHireDTLBean : [{  status : "I",srNo : 0 }],
            lCharterHireStmtBean:[],
            lVAInsuranceBean:[]
        });
        
        angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(emptyRow,emptyIndex){
            if(emptyRow.lVAInsuranceBean.length==0){
                $scope.addInsuranceRow($scope.charterHireHDRDynamicBean.charterHirDynObj[emptyIndex],'Tab '+numLbl);  
              
            }           
        });
    };
    /**
     * remove Tab
     */
    $scope.removeTab = function(tab) {
        $scope.tabrow = [];
        angular.forEach(tab, function(row, index) {
            var check = $("#SubTab"+(index+1)).attr('class').split(' ')[1];
            ///var check = row.active;// $('#section' + index + ':checked').val();
            var deletedCharterHireCode ="";
            if (check == undefined || check == "") {
                $scope.tabrow.push(row);
            }
        });
        $scope.charterHireHDRDynamicBean.charterHirDynObj = $scope.tabrow;        
    };
    
    

    
    /** ***** Vessel Master ****** */
    /**
     * Fetching Edit Details
     */
    $scope.getVesselApprovalObj = function() {
        $http.get('app/vesselapproval/getvesselapproval/' + $scope.vesselApprovalId).success(function(result) {
            if (result.success) {
                console.log("result:::::::::::::EDIT::::::");
                console.log(result);
                //$scope.CharterHire = result.charterHireStmtBean; // Charter Hire Statement - old
                
                $scope.lAllocationTypeBean = result.lAllocationTypeBean;
                $scope.insuranceTypeList = result.insuranceTypeList;
                $scope.charterList = result.charterList;
                $scope.currencyList = result.currencyList;
                $scope.sMonths = result.sMonths;
                $scope.sDays = result.sDays;
                $scope.periodTypes = result.periodTypes;

                $scope.vesselMasterBean = result.vesselMasterBean;

                if ($scope.vesselMasterBean.status == "RA") {
                    $scope.statusRA = true;
                } else if ($scope.vesselMasterBean.status == "A") {
                    $scope.statusA = true;
                } else if ($scope.vesselMasterBean.status == "P") {
                    $scope.statusP = true;
                }
                if ($scope.vesselMasterBean.isFlag == 'S') {
                    $scope.vesselMasterBean.isFlag = 'Owned - MARSALINER';
                } else if ($scope.vesselMasterBean.isFlag == 'O') {
                    $scope.vesselMasterBean.isFlag = 'Owned - Chartered out';
                } else if ($scope.vesselMasterBean.isFlag == 'C') {
                    $scope.vesselMasterBean.isFlag = 'Chartered - MARSALINER';
                } else if ($scope.vesselMasterBean.isFlag == 'J') {
                    $scope.vesselMasterBean.isFlag = 'Chartered - JV';
                } else if ($scope.vesselMasterBean.isFlag == 'T') {
                    $scope.vesselMasterBean.isFlag = 'Third Party';
                } else if ($scope.vesselMasterBean.isFlag == 'R') {
                    $scope.vesselMasterBean.isFlag = 'Owners Trading';
                } else if ($scope.vesselMasterBean.isFlag == 'U') {
                    $scope.vesselMasterBean.isFlag = 'Owners - ThirdParty';
                }
             
               // $scope.charterHireHDRBean = result.charterHireHDRBean;
               
               /* $scope.changeMin(result.charterHireHDRBean.charterPeriodMinType);
                $scope.changeMax(result.charterHireHDRBean.charterPeriodMaxType);
                $scope.charterHireHDRBean.charterPeriodMinCount = parseInt(result.charterHireHDRBean.charterPeriodMinCount);
                $scope.charterHireHDRBean.charterPeriodMaxCount = parseInt(result.charterHireHDRBean.charterPeriodMaxCount);
                if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.currencyCode)) {
                    $scope.charterHireHDRBean.currencyCode = '';
                }
                if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.chartererCode)) {
                    $scope.charterHireHDRBean.chartererCode = '';
                }

                if ($scope.charterHireHDRBean.lChaterHireDTLBean.length == 0) {
                    $scope.addCHDtlRow();
                }
                if ($scope.charterHireHDRBean.charterPeriodMaxCount == 0) {
                    $scope.charterHireHDRBean.charterPeriodMaxCount = '';
                }
                if ($scope.charterHireHDRBean.charterPeriodMinCount == 0) {
                    $scope.charterHireHDRBean.charterPeriodMinCount = '';
                }*/

               /* $scope.lVAInsuranceBean = result.lVAInsuranceBean;
                if ($scope.lVAInsuranceBean.length == 0) {
                    $scope.addInsRow();
                }*/
                
                debugger;
                
                /**
                 * charter hire multi tab
                 */
                console.log("result.lvesselApprovalHDRBean::::::::::::::::EDIT::::::");
                console.log(result.lvesselApprovalHDRBean);
               
                $scope.charterHireHDRDynamicBean.charterHirDynObj = result.lvesselApprovalHDRBean;
                    angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(chtabrow,chTabIndex){
                        debugger;
                        
                        //Tab 1 - Charter Hire Master
                        $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].chartererCode= result.lvesselApprovalHDRBean[chTabIndex].chartererCode;
                        
                        $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].title='CH - '+(chTabIndex+1);
                        if(chtabrow.tabNo=="" || chtabrow.tabNo==null || chtabrow.tabNo==undefined){
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].tabNo="Tab "+(chTabIndex+1);
                        }else{
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].tabNo=chtabrow.tabNo;    
                        }
                        
                        angular.forEach(chtabrow.lChaterHireDTLBean,function(chDtlRow,chDtlIndex){                            
                            if(chDtlRow.tabNo=="" || chDtlRow.tabNo==null || chDtlRow.tabNo==undefined){
                                chtabrow.lChaterHireDTLBean[chDtlIndex].tabNo="Tab "+(chTabIndex+1);
                            }else{
                                chtabrow.lChaterHireDTLBean[chDtlIndex].tabNo=chDtlRow.tabNo;    
                            }
                        });
                        $scope.changeMin(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMinType);
                        $scope.changeMax(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMaxType);
                        $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMinCount = parseInt(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMinCount);
                        $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMaxCount = parseInt(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMaxCount);
                        $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].addComm = result.lvesselApprovalHDRBean[chTabIndex].addComm;
                        if (utilsService.isUndefinedOrNull($scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].currencyCode)) {
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].currencyCode = '';
                        }
                        if(utilsService.isUndefinedOrNull($scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].chartererCode)) {
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].chartererCode = '';
                        }
                        if($scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].lChaterHireDTLBean.length == 0) {
                            $scope.addCHDtlRow();
                        }
                        if($scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMaxCount == 0) {
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMaxCount = '';
                        }
                        if($scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMinCount == 0) {
                            $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMinCount = '';
                        }
                        
                        //Tab 2 - Charter Hire Statement Tab
                        
                        var chStmtIn = chTabIndex+1;
                        var slnodata=1;
                        angular.forEach(result.lvesselApprovalHDRBean[chTabIndex].lCharterHireStmtBean,function(chstRow,chstIndex){
                            debugger;
                            chstRow.tabNo = "Tab "+(chTabIndex+1);
                            if(chstRow.days>=15){
                                if(chstIndex !=0 && slnodata == result.lvesselApprovalHDRBean[chTabIndex].lCharterHireStmtBean[chstIndex-1].srno){
                                    slnodata=slnodata+1;
                                }
                                chstRow.srno=slnodata++;
                            }else{
                                chstRow.srno=slnodata;
                            }
                            
                        });
                        debugger;
                        if(chtabrow.tabNo=="" || chtabrow.tabNo==null || chtabrow.tabNo==undefined){
                            $scope.lVAInsuranceBean = [];
                            if ($scope.lVAInsuranceBean.length == 0) {
                                $scope.addInsRow(chTabIndex+1);
                                
                            }
                        }else{
                            $scope.lVAInsuranceBean = result.lvesselApprovalHDRBean[chTabIndex].lVAInsuranceBean;
                            if ($scope.lVAInsuranceBean.length == 0) {
                                $scope.addInsRow(chTabIndex+1);
                                
                            }else{
                                angular.forEach($scope.lVAInsuranceBean,function(insRow,insIndex){
                                    insRow.tabNo = "Tab "+(chTabIndex+1);
                                });
                            }    
                        }
                        //Tab 3 - Insurance Tab 
                        
                    });          
            }
        }).error(function(result) {

        })
    };
    $scope.getVesselApprovalObj();
    
    $scope.deleteInsRow = function(insuranceBean) {
        insuranceBean.status = 'D';
    };
/*
    $scope.addInsRow = function(row) {
        debugger;
        row.lVAInsuranceBean.push({
            'insuranceId' : 0,
            'vesselApprovalId' : $scope.vesselMasterBean.vesselApprovalId,
            'status' : 'I',
            'tabNo' :'Tab '
        });
    };*/
    $scope.addInsRow = function(index) {
        $scope.lVAInsuranceBean.push({
            'insuranceId' : 0,
            'vesselApprovalId' : $scope.vesselMasterBean.vesselApprovalId,
            'status' : 'I',
             'tabNo' :'Tab '+index
        });
    };
    
    $scope.addInsuranceRow = function(row,tabNo) {
        row.lVAInsuranceBean.push({
            'insuranceId' : 0,
            'vesselApprovalId' : $scope.vesselMasterBean.vesselApprovalId,
            'status' : 'I',
             'tabNo' : tabNo
        });        
    };
    /**
     * auto suggest - fetch selected charter hire name
     * 
     *  @param $model, charterHireHdrBean
     */
    $scope.fetchSelectedCharterhireName=function($model,charterHireHDRBean){
        if($scope.charterList.length>0){
            angular.forEach($scope.claimVesselList, function(key,index){
                if ($model === key.id){
                    charterHireHDRBean.chartererCode = key.id;    
                }else{
                    charterHireHDRBean.chartererCode=$model;
                }  
            })
        }else{
            charterHireHDRBean.chartererCode=$model;
        }
        return charterHireHDRBean.chartererCode;
      }
    
    /**
     * add Claim Vessel
     */
    $scope.addCharterHireName = function(newChartererValue){
        if(newChartererValue!="" && newChartererValue!=undefined && newChartererValue!=null){
            $http.post('app/vesselapproval/addCharterName?newChartererValue='+newChartererValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Charterer Name Updated Successfully");
                    $scope.getCharterNameList();
                    $scope.charterHireHDRBean.chartererCode=newChartererValue;
                }else{
                    logger.logError("Charterer Name Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Charterer Name..!");
        }
       
    }
    /**
     * charter Hire Name List
     */
    $scope.getCharterNameList = function() {
        $http.get('app/vesselapproval/getCharterNameList').success(function(data) {
            if (data.success) {
                $scope.charterNameList = data.charterNameList;
            }
        }).error(function(data) {
        });
    }
    $scope.getCharterNameList();



   

    /*
     * $scope.$validationOptions = { isolatedScope : $scope };
     */

    /**
     * type Flag
     */
    $scope.typeFlag = [ 'Owned - MARSALINER', 'Owned - Chartered out', 'Chartered - MARSALINER', 'Chartered - JV', 'Third Party', 'Owners Trading', 'Owners - ThirdParty' ];

    /**
     * save Vessel Detail
     */
    $scope.saveVesselDetail = function() {
        if (new validationService().checkFormValidity($scope.vesselDetailForm)) {
            debugger;
            $scope.vesselMasterBean.status = 'D';
            $http.post('app/vesselapproval/savevesselmaster', $scope.vesselMasterBean).success(function(result) {
                if (result.success) {
                    $scope.vesselMasterBean = result.vesselMasterBean;
                    $scope.statusRA = false;
                    logger.logSuccess("Saved successfully");
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
            return true;
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselDetailForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };
    
    /**
     * submit vessel detail
     */
    $scope.submitVesselDetail = function() {

        if (new validationService().checkFormValidity($scope.vesselDetailForm)) {           
            $scope.vesselMasterBean.status = 'A';
            $http.post('app/vesselapproval/savevesselmaster', $scope.vesselMasterBean).success(function(result) {
                if (result.success) {
                    $scope.vesselMasterBean = result.vesselMasterBean;
                    logger.logSuccess("Saved successfully");
                    $state.go('app.operations.postfixture.list');
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
            return true;

        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselDetailForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }

    };
    
    
    $('.datepicker').find('.datepicker').on("click", function() {
    });
    
    
    /**
     * save Charter Hire Master
     */
    $scope.saveCharterHire = function(charterHireForm) {
        
           $scope.charterHireForm = charterHireForm;
            debugger; 
            var charterLogErrMessage="",loggerMsg="", isFlag=true,isSave = false,dateErrorMsg=""; 
            if ($scope.vesselMasterBean.isFlag == 'Owners Trading' || $scope.vesselMasterBean.isFlag == 'Owners - ThirdParty') {
                /*for ( var chDynIndex in $scope.charterHireHDRDynamicBean.charterHirDynObj) {*/
                 angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(chDynRow,chDynIndex){
                     /*chDynRow.offHireDate = angular.element('#offHireDate'+dateIndex).children().contents()[0].value;
                     chDynRow.onHireDate = angular.element('#onHireDate'+dateIndex).children().contents()[0].value;
                    // chDynRow.charterFromDate = angular.element('#charterFromDate'+dateIndex).children().contents()[0].value;
                    // chDynRow.charterToDate = angular.element('#charterToDate'+dateIndex).children().contents()[0].value;
                        chDynRow.laycanDate = angular.element('#laycanDate'+dateIndex).children().contents()[0].value;
                   */
                     var dateIndex=parseInt(chDynIndex)+1;
                     chDynRow.offHireDate = angular.element('#offHireDate'+dateIndex).children().contents()[0].value;
                     chDynRow.onHireDate = angular.element('#onHireDate'+dateIndex).children().contents()[0].value;
                  //   chDynRow.charterFromDate = angular.element('#charterFromDate'+dateIndex).children().contents()[0].value;
                   //  chDynRow.charterToDate = angular.element('#charterToDate'+dateIndex).children().contents()[0].value;
                     chDynRow.laycanDate = angular.element('#laycanDate'+dateIndex).children().contents()[0].value;

                     
                    debugger;
                    var chHdrBeanTmp = angular.copy($scope.charterHireHDRDynamicBean.charterHirDynObj[parseInt(chDynIndex)]);
                    chHdrBeanTmp.vesselCode = $scope.vesselMasterBean.vesselCode;
                    chHdrBeanTmp.vesselMainCode = $scope.vesselMasterBean.vesselMainCode;
                    chHdrBeanTmp.owner = $scope.vesselMasterBean.owner;
                    chHdrBeanTmp.vesselApprovalId = $scope.vesselMasterBean.vesselApprovalId;
                    var saveCnt = 0;
                    for ( var index in chHdrBeanTmp.lChaterHireDTLBean) {
                        if (chHdrBeanTmp.lChaterHireDTLBean[index].status == "I" || chHdrBeanTmp.lChaterHireDTLBean[index].status == "U") {
                            saveCnt = saveCnt + 1;
                        }
                        if (formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].fromDate) > formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].toDate)) {
                            saveCnt=0;
                            isSave = false;
                            if(charterLogErrMessage==""){
                                charterLogErrMessage = "Tab "+chHdrBeanTmp.tabNo+": From date should be less than To Date at row " + (parseInt(index) + parseInt(1));
                            }else{
                                charterLogErrMessage += "<br>Tab "+chHdrBeanTmp.tabNo+": From date should be less than To Date at row " + (parseInt(index) + parseInt(1)); 
                            }
                            
                            //logger.logError("From date should be less than To Date at row " + (parseInt(index) + parseInt(1)));
                        }
                        if (parseInt(index) != 0) {
                            if (formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].fromDate) < formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index - 1].toDate)) {
                                saveCnt=0;
                                isSave = false;
                                if(charterLogErrMessage==""){
                                    charterLogErrMessage = ""+chHdrBeanTmp.tabNo+" : From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index));
                                }else{
                                    charterLogErrMessage += "<br>"+chHdrBeanTmp.tabNo+" : From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index)); 
                                }
                                //logger.logError("From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index)));

                            }
                        }
                    }
                    
                });
                 loggerMsg = charterLogErrMessage;
                 if(loggerMsg !=""){
                     isSave = false;                      
                     logger.logError(loggerMsg);
                 }else{
                     isSave = true;
                 }
            } else {
                debugger;
                /*for ( var chDynIndex in $scope.charterHireHDRDynamicBean.charterHirDynObj) {*/
                 angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(chDynRow,chDynIndex){
                    debugger;
                    var dateIndex=parseInt(chDynIndex)+1;
                    chDynRow.offHireDate = angular.element('#offHireDate'+dateIndex).children().contents()[0].value;
                    chDynRow.onHireDate = angular.element('#onHireDate'+dateIndex).children().contents()[0].value;
                 //   chDynRow.charterFromDate = angular.element('#charterFromDate'+dateIndex).children().contents()[0].value;
                  //  chDynRow.charterToDate = angular.element('#charterToDate'+dateIndex).children().contents()[0].value;
                    chDynRow.laycanDate = angular.element('#laycanDate'+dateIndex).children().contents()[0].value;

                    
                    if (new validationService().checkFormValidity($scope.charterHireForm)) {
                        var  chHdrBeanTmp = angular.copy($scope.charterHireHDRDynamicBean.charterHirDynObj[parseInt(chDynIndex)]);
                        chHdrBeanTmp.vesselCode = $scope.vesselMasterBean.vesselCode;
                        chHdrBeanTmp.vesselMainCode = $scope.vesselMasterBean.vesselMainCode;
                        chHdrBeanTmp.owner = $scope.vesselMasterBean.owner;
                        chHdrBeanTmp.vesselApprovalId = $scope.vesselMasterBean.vesselApprovalId;
                        var saveCnt = 0;
                        for ( var index in chHdrBeanTmp.lChaterHireDTLBean) {
                            debugger;
                            if (chHdrBeanTmp.lChaterHireDTLBean[index].status == "I" || chHdrBeanTmp.lChaterHireDTLBean[index].status == "U") {
                               // saveCnt = saveCnt + 1;
                                charterLogErrMessage="";
                            }
                            
                            if((chHdrBeanTmp.lChaterHireDTLBean[index].fromDate!=null && chHdrBeanTmp.lChaterHireDTLBean[index].toDate!=null)){
                                if (formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].fromDate) > formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].toDate)) {
                                    saveCnt=0;
                                    isSave = false;
                                    if(charterLogErrMessage==""){
                                        charterLogErrMessage = ""+chHdrBeanTmp.tabNo+" : From date should be less than To Date at row " + (parseInt(index) + parseInt(1));
                                    }else{
                                        charterLogErrMessage += "<br>"+chHdrBeanTmp.tabNo+" : From date should be less than To Date at row " + (parseInt(index) + parseInt(1)); 
                                    }
                                    //logger.logError("From date should be less than To Date at row " + (parseInt(index) + parseInt(1)));
                                }
                            }else{
                                if((chHdrBeanTmp.lChaterHireDTLBean[index].fromDate!=null && chHdrBeanTmp.lChaterHireDTLBean[index].toDate==null)){
                                    if((chHdrBeanTmp.lChaterHireDTLBean[index].fromDate!="" && chHdrBeanTmp.lChaterHireDTLBean[index].toDate!="")){
                                        dateErrorMsg = "<br>"+chHdrBeanTmp.tabNo+" : To date should not be empty at row " + (parseInt(index) + parseInt(1));    
                                    }else{
                                        dateErrorMsg ="";
                                    }
                                    
                                }else if((chHdrBeanTmp.lChaterHireDTLBean[index].fromDate==null && chHdrBeanTmp.lChaterHireDTLBean[index].toDate!=null)){
                                    if((chHdrBeanTmp.lChaterHireDTLBean[index].fromDate!="" && chHdrBeanTmp.lChaterHireDTLBean[index].toDate!="")){
                                        dateErrorMsg = "<br>"+chHdrBeanTmp.tabNo+" :  From date should not be empty at row " + (parseInt(index) + parseInt(1));    
                                    }else{
                                        dateErrorMsg="";    
                                    }                                    
                                }else{
                                    dateErrorMsg="";
                                }
                            }
                            
                            if (parseInt(index) != 0) {
                                if (formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index].fromDate) < formatDateTime(chHdrBeanTmp.lChaterHireDTLBean[index - 1].toDate)) {
                                    saveCnt=0;
                                    isSave = false;
                                    
                                    if(charterLogErrMessage==""){
                                        charterLogErrMessage = ""+chHdrBeanTmp.tabNo+" : From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index));
                                    }else{
                                        charterLogErrMessage += "<br>"+chHdrBeanTmp.tabNo+" : From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index)); 
                                    }
                                    
                                   // logger.logError("From date at row " + (parseInt(index) + parseInt(1)) + " should be greater than  To Date value of row " + (parseInt(index)));

                                }
                            }
                        }
                       /* if (saveCnt == 0) {
                            isSave = false;
                        }else{
                            isSave = true;
                        }*/
                        
                        loggerMsg = charterLogErrMessage+dateErrorMsg;
                        if(loggerMsg !=""){
                            isSave = false;                      
                            logger.logError(loggerMsg);
                        }else{
                            isSave = true;
                        }  
                    } else {
                        toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.charterHireForm.$validationSummary), 555000, 'trustedHtml');
                    }
                });
                              
            }
            
            if (isSave){
               $scope.saveCharterHireBean($scope.charterHireHDRDynamicBean);
             }
    };

    $scope.saveCharterHireBean = function(charterHirDynObj){
        angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(row,index){
            row.vesselCode = $scope.vesselMasterBean.vesselCode;
            row.vesselMainCode = $scope.vesselMasterBean.vesselMainCode;
            row.owner = $scope.vesselMasterBean.owner;
            row.vesselApprovalId = $scope.vesselMasterBean.vesselApprovalId;
        });
        debugger;
        console.log("SAVE::::::::::::::::charterHirDynObj:::::::::::::::::::::");
        console.log($scope.charterHireHDRDynamicBean.charterHirDynObj);
        $http.post('app/vesselapproval/saveMultiTabCharterhirebean', $scope.charterHireHDRDynamicBean.charterHirDynObj).success(function(result) {
            
            if (result.success) {
                console.log(result.lvesselApprovalHDRBean);
                $scope.charterHireHDRDynamicBean.charterHirDynObj = result.lvesselApprovalHDRBean;   
                angular.forEach($scope.charterHireHDRDynamicBean.charterHirDynObj,function(chtabrow,chTabIndex){
                    $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].title='CH - '+(chTabIndex+1);
                    $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMinCount = parseInt(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMinCount);
                    $scope.charterHireHDRDynamicBean.charterHirDynObj[chTabIndex].charterPeriodMaxCount = parseInt(result.lvesselApprovalHDRBean[chTabIndex].charterPeriodMaxCount);
                });                
                logger.logSuccess("Saved successfully");
            } else if (result.message) {
                // charter period was rejected (gap or overlap) - stay on the screen
                // so the dates can be corrected
                logger.logError(result.message);
            } else {
                logger.logError("Selected Vessel is Not Approved");
                $state.go('app.operations.postfixture.list');
            }
        }).error(function(result) {
            logger.logError("Error.Unable to save");
        })
    }
    
    
    $scope.addCHDtlRow = function() {
        debugger;
        $scope.charterHireHDRBean.lChaterHireDTLBean.push({
            status : "I",
            srNo : 0,
            jvCharterHireAmount : 0
        });
    }
    $scope.delCHDtlRow = function(chDtl) {
        chDtl.status = 'D';
    };
    
    /**
     * export Print Charter Hire Dtl Row
     */
    $scope.expCHDtlRow = function(chaterHireDTLBean, indx) {
        debugger;
        chaterHireDTLBean.fromDate = $('#fromDate' + indx).find(':text').val();
        chaterHireDTLBean.toDate = $('#toDate' + indx).find(':text').val();
        var charterHireDtlList = [];
        
        var charterHireHdr = angular.copy($scope.charterHireHDRBean);
        
        var charterHireDtl = angular.copy(chaterHireDTLBean);
        if (!$scope.checkValidDateRange(charterHireDtl.fromDate, charterHireDtl.toDate)) {
            logger.logError("Please select to Date should greater than the form date");
        } else if (charterHireDtl.charterHireAmount == null || charterHireDtl.charterHireAmount == '' || charterHireDtl.charterHireAmount == undefined || isNaN(charterHireDtl.charterHireAmount)) {
            logger.logError("Please enter charter hire amount");
        } else if (charterHireDtl.ownersExpenses == null || charterHireDtl.ownersExpenses == '' || charterHireDtl.ownersExpenses == undefined || isNaN(charterHireDtl.ownersExpenses)) {
            logger.logError("Please enter owners expenses");
        } else {
            if (charterHireHdr.communication == null || charterHireHdr.communication == '' || charterHireHdr.communication == undefined || isNaN(charterHireHdr.communication)) {
                charterHireHdr.communication = 0;
            } else {
                charterHireHdr.communication = charterHireHdr.communication;
            }
            if (charterHireHdr.lashin == null || charterHireHdr.lashin == '' || charterHireHdr.lashin == undefined || isNaN(charterHireHdr.lashin)) {
                charterHireHdr.lashin = 0;
            } else {
                charterHireHdr.lashin = charterHireHdr.lashin;
            }
            charterHireHdr.dateDiffDays = $scope.dayDiff(charterHireDtl.fromDate, charterHireDtl.toDate);
            var usdAmt = $filter('number')((parseFloat(charterHireDtl.charterHireAmount) / parseFloat(charterHireHdr.exchangeRate)), 2);
            charterHireHdr.charterHireUsdAmount = parseFloat(usdAmt);

            var tot = ((charterHireHdr.dateDiffDays) * (charterHireHdr.charterHireUsdAmount));
            var totAmt = $filter('number')(tot, 2);
            charterHireHdr.totalAmount = parseFloat(totAmt);

            charterHireHdr.totalAmount = parseFloat(charterHireHdr.totalAmount);
            var commisAmt = $filter('number')((2.5 / 100) * parseFloat(charterHireHdr.totalAmount), 2);
            charterHireHdr.commissionPercent = parseFloat(commisAmt);
            var netAmt = $filter('number')((parseFloat(charterHireHdr.totalAmount) + parseFloat(charterHireHdr.communication) + parseFloat(charterHireHdr.lashin)) - (parseFloat(charterHireHdr.commissionPercent) + parseFloat(charterHireDtl.ownersExpenses)));
            charterHireHdr.netAmount = parseFloat(netAmt);
            charterHireDtlList.push(charterHireDtl);
            charterHireHdr.lChaterHireDTLBean = charterHireDtlList;

            $http.post('app/vesselapproval/print', charterHireHdr).success(function(response) {
                var mywindow = $window.open('', 'Simatech', 'height=700,width=800,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                mywindow.document.write(response);
                mywindow.document.close(); // necessary for IE >= 10
                mywindow.focus(); // necessary for IE >= 10
                mywindow.print();
            }).error(function(data) {
            });
        }
    }

   
    
    /**
     * Update Charter Hire Row
     */
    $scope.updateRow = function(chaterHireStmtBean) {
        
        debugger;
        if(chaterHireStmtBean.charter_From_Period != undefined){
            if(chaterHireStmtBean.charter_To_Period != undefined){     
        console.log(chaterHireStmtBean);
        // chaterHireDTLBean.fromDate= $('#fromDate'+indx).find(':text').val();
        console.log("chaterHireStmtBean:::::::::::::::::::");
        console.log(chaterHireStmtBean);
         $http.post('app/vesselapproval/updateCharterHireStmtBean', chaterHireStmtBean).success(function(result) {
            if (result.success) {
                logger.logSuccess("Updated successfully");
            } else {
                logger.logError("Error.Unable to save");
                // $state.go('app.operations.postfixture.list');
            }
        }).error(function(result) {
            logger.logError("Error.Unable to save");
        }) 
        }   else{
                    logger.logError("To Date is Empty");
                }
        }   else{
            logger.logError("From Date is Empty");
        }
    }
    /**
     * send mail
     * 
     * @param obj
     */
    $scope.sendMail = function(obj) {
        $http.post('app/vesselapproval/sendMailCharter', obj).success(function(response) {
            if (response.success) {
                logger.logSuccess('Mail sent Successfully..!');
                obj.manageName = response.manageName;
            } else {
                logger.logError('Mail not sent');
            }
        }).error(function(result) {
            logger.logError("Error.Mail not sent");
        })
    }
    
    
    $scope.approveStmt = function(obj) {
        // O,S are chartered out 
        //C are charterd in 
        if(obj.flag =="O" || obj.flag =="S" ||obj.flag =="C"){
            debugger;
        $http.post('app/vesselapproval/generateStmtInvoice', obj).success(function(response) {
            if (response.success) {
                logger.logSuccess('Approved  Successfully..!');
                obj.manageName = response.manageName;
            } else {
                logger.logError('SomeThing went wrong .Not approved..!');
            }
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        })
        }else{
            logger.logError("Error Please Try Again");
        }
    }
    /**
     * export charter hire excel
     */
    $scope.exportData = function(chaterHireStmtBean) {
        debugger;
        console.log(chaterHireStmtBean);
        $http.post('app/vesselapproval/generateCharterHireReport', chaterHireStmtBean).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                $scope.CharterHire.filePath = "filePath/" + data.fileName;
                $scope.CharterHire.fileName = data.fileName;
                $timeout(function() {
                    $('#tbExcelExport').simulateClick('click')
                }, 100);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    /**
     * export charter hire soa excel
     */
    $scope.exportVesselCharterSoa = function(vesselCode) {
        debugger;
        console.log(vesselCode);
        $http.post('app/vesselapproval/CharterHireSOAReport', vesselCode).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                $scope.CharterHire.filePath = "filePath/" + data.fileName;
                $scope.CharterHire.fileName = data.fileName;
                $timeout(function() {
                    $('#tbExcelExport').simulateClick('click')
                }, 100);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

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

    $scope.ChaterHireDTLBean = {
        vessel : ''
    }
    
    $scope.executeCharterSoa = function(obj) {
        debugger;
        console.log(obj);
        $http.post('app/vesselapproval/RunSoa', obj).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    /**
     * approve mail to billing
     */
    $scope.approveMailToBilling = function(chaterHireHDRBean, chaterHireDTLBean, indx) {
        debugger;
        // chaterHireDTLBean.fromDate= $('#fromDate'+indx).find(':text').val();
        chaterHireDTLBean.vessel = chaterHireHDRBean.vesselName;
        $http.post('app/vesselapproval/approveMailToBilling', chaterHireDTLBean).success(function(result) {
            if (result.success) {
                logger.logSuccess("Mail Sent Successfully");
            } else {
                logger.logError("Error In Mail Sending");
                // $state.go('app.operations.postfixture.list');
            }
        }).error(function(result) {
            logger.logError("Error In Mail Sending");
        })
    }

    
    $scope.dayDiff = function(firstDate, secondDate) {
        var date2 = new Date($scope.formatString(secondDate));
        var date1 = new Date($scope.formatString(firstDate));
        var timeDiff = Math.abs(date2.getTime() - date1.getTime());
        var dayDifference = Math.ceil(timeDiff / (1000 * 3600 * 24));

        return dayDifference;

    }
    
    
    $scope.checkValidDateRange = function(firstDate, secondDate) {
        var date2 = new Date($scope.formatString(secondDate));
        var date1 = new Date($scope.formatString(firstDate));
        var validDt = false;
        if (date1 < date2) {
            validDt = true;
        } else {
            validDt = false;
        }
        return validDt;
    }

    $scope.formatString = function(format) {
        var day = parseInt(format.substring(0, 2));
        var month = parseInt(format.substring(3, 5));
        var year = parseInt(format.substring(6, 10));
        var date = new Date(year, month - 1, day);
        return date;
    }

    $scope.expCHDtlRow1 = function(chDtl) {
        var pdf = new jsPDF();
        var specialElementHandlers = {
            // element with id of "bypass" - jQuery style selector
            '#bypassme' : function(element, renderer) {
                // true = "handled elsewhere, bypass text extraction"
                return true
            }
        };

        // all coords and widths are in jsPDF instance's declared units
        // 'inches' in this case
        pdf.fromHTML($('#exportPdfContent').html(), // HTML string or DOM elem
                                                    // ref.
        15, // x coord
        15, { // y coord
            'width' : 170, // max width of content on PDF
            'elementHandlers' : specialElementHandlers
        });

        // function (dispose) {
        // // dispose: object with X, Y of the last line add to the PDF
        // // this allow the insertion of new lines after html
        pdf.save('AgencyTariffAgreement.pdf');
        // }, margins);
    };

    $scope.filterDeletedDtl = function(chDtl) {
        return chDtl.status === 'D' ? false : true;
    };

    $scope.$watch('charterHireHDRBean.currencyCode', function(newVal, oldVal) {
        if (!utilsService.isUndefinedOrNull(newVal)) {
            debugger;
            $http.get('app/charterHireMaster/exchangeRate?currencyCode=' + newVal).success(function(result) {
                $scope.charterHireHDRBean.exchangeRate = result;
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
        }
    }, true);

    /** ***** Insurance Master ****** */
    $scope.filterDeleted = function(insuranceBean) {
        return insuranceBean.status === 'D' ? false : true;
    };

 
    /**
     * save insurance
     */
    $scope.saveInsurance = function(insuranceForm,insuranceData) {
        debugger;
        $scope.insuranceForm = insuranceForm;
       // if (new validationService().checkFormValidity($scope.insuranceForm)) {
            var insList = angular.copy(insuranceData.lVAInsuranceBean);
            for ( var insIndex in insList) {
                insList[insIndex].periodFrom =  insList[insIndex].periodFrom ;
                insList[insIndex].periodTo =  insList[insIndex].periodTo ;
            }
            console.log(insList);
            angular.forEach(insList, function(key,index){
                debugger;
                if(key.insuranceId==0)
                    delete key['insuranceId'];
                
                if(key.vesselApprovalId == '0'){
                    insList.splice(index,1);
                }
                console.log(insList);
            });   
            $http.post('app/vesselapproval/saveinsurancebean', insList).success(function(result) {
                if (result.success) {
                    $scope.lVAInsuranceBean = [];
                    $scope.lVAInsuranceBean = result.lVAInsuranceBean;
                    logger.logSuccess("Saved successfully");
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            }) 
            return true;
       /* } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insuranceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }*/
    };


   
});
app.controller('chTabCtrl', function($scope,$http, $filter,logger,$timeout,utilsService,ngDialog,$rootScope, $injector, $http, $stateParams, $location,   $state, sharedProperties, $window, $modal, toaster, validationService, $compile,$controller){  
    
    
    $scope.filterDeletedDtl = function(chDtl) {
        return chDtl.status === 'D' ? false : true;
    };
    $scope.addCHDtlRow = function() {
        debugger;
        $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean.push({
            status : "I",
            srNo : 0
        });
    }
    $scope.delCHDtlRow = function(chDtl) {
        chDtl.status = 'D';
    };
    
    $scope.fetchSelectedDynamicCharterhireName=function($model,charterHireHDRBean){
        if($scope.charterList.length>0){
            angular.forEach($scope.charterNameList, function(key,index){
                if ($model === key.id){
                    charterHireHDRBean.chartererCode = key.id;    
                }else{
                    charterHireHDRBean.chartererCode=$model;
                }  
            })
              
            
        }else{
            charterHireHDRBean.chartererCode=$model;
        }
        return charterHireHDRBean.chartererCode;
      }
    
    /**
     * add Charter Hire
     */
    /*$scope.addDynamicCharterHireName = function(newChartererValue){
        if(newChartererValue!="" && newChartererValue!=undefined && newChartererValue!=null){
            $http.post('app/vesselapproval/addCharterName?newChartererValue='+newChartererValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Charterer Name Updated Successfully");
                    $scope.getDynCharterNameList();
                    $scope.charterHireHDRBean.chartererCode=newChartererValue;
                }else{
                    logger.logError("Charterer Name Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Charterer Name..!");
        }
    }*/
    
    
    $scope.addDynamicCharterHireName = function(newChartererValue) {
        if(newChartererValue!=null && newChartererValue!='' && newChartererValue != '-' && newChartererValue!=undefined){
            ngDialog.open({
                scope : $scope,
                template : 'views/operations/vesselapproval/customerAdd',
                controller : $controller('customerAddCtrl', {
                    $stateParams :$stateParams,
                    $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                    logger:logger, utilsService:utilsService, $state:$state, $window:$window
                }),
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
             
        }
    }
    
    $scope.getDynCharterNameList = function() {
        $http.get('app/vesselapproval/getCharterNameList').success(function(data) {
            if (data.success) {
                $scope.charterNameList = data.charterNameList;
            }
        }).error(function(data) {
        });
    }
    
    /**
     * fetch Exchange Rate with selection of currency
     */
    $scope.$watch('charterHireHDRDynamicBean.charterHirDynObj[trIndex].currencyCode', function(newValue, oldValue) {
        if (!utilsService.isUndefinedOrNull(newValue)) {
            $http.get('app/charterHireMaster/exchangeRate?currencyCode=' + newValue).success(function(result) {
                $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].exchangeRate=result;
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
        }
    });
});

app.controller('customerAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,toaster, $stateParams,validationService) {
    debugger;
    
        $scope.isEdit = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        
        $scope.saveData = function(CustomerMasterForm,CustomerMasterData,displayedCollection) {
                    $scope.submit(CustomerMasterForm,CustomerMasterData,displayedCollection);
        };

        $scope.isShow = '';
        $scope.customerTypeHeadList = [];
        $scope.portList = [];
        $scope.payerList = [];
        $scope.rowCollection = [];
        $scope.countryList = [];
        $scope.currencyList = [];
        $scope.paymentCenterList = [];
        $scope.cityList=[]  ;
        $scope.customerShortNameList=[];
        $scope.employeeList = [];
        
        $scope.typeofCustomerList=[{id:'MLO',text:'CUSTOMER'},{id:'PAYER',text:'PAYER'}];
        $scope.customerCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
                                     {id:'CAT_C',text:'CAT C'}];
        $scope.categoryWiseList=[{id:'NV1',text:'NV-1'},{id:'NV2',text:'NV-2'},{id:'NV3',text:'NV-3'},{id:'NV4',text:'NV-4'},
                                 {id:'NV5',text:'NV-5'},{id:'MLO',text:'Customer'},{id:'JVP',text:'JVP'},{id:'AGENT',text:'AGENT'}];
        $scope.controllingAgentList=[{id:'IND',text:'IND AGENT'},{id:'PAK',text:'PAK AGENT'},{id:'KWT',text:'KWT AGENT'},{id:'DMM',text:'DMM AGENT'},
                                 {id:'CMB',text:'CMB AGENT'},{id:'BAH',text:'BAH AGENT'},{id:'QTR',text:'QTR AGENT'},{id:'PKL',text:'PKL AGENT'},
                                 {id:'SIN',text:'SIN AGENT'},{id:'MCT',text:'MCT AGENT'},{id:'BAB',text:'BAB AGENT'},{id:'MUN',text:'MUN AGENT'},{id:'DXB',text:'DXB AGENT'}]
        
        $scope.isCustomFollowEdit = false;
      
        
        $scope.CustomerMasterData = {
                customerName : '',
                address : '',
                area : '',
                countryName : '',
                faxNo : '',
                email : '',
                currency : '',
                bookingCntctPrsn : '',
                pricingCntctPrsn : '',
                operationsCntctPrsn : '',
                financeCntctPrsn : '',
                teleNumber : '',
                shipper : '',
                consignee : '',
                notifyParty : '',
                agreementParty : '',
                jVPartner : '',
                shareOfRVC : '',
                slotSwap : '',
                costRevenueSpaceShare : '',
                deadFreight : '',
                paymentCenter : '',
                active : "Y",
                slotOperator : "N",
                subSlot : "N",
                emailBooking : '',
                emailPricing : '',
                emailOperations : '',
                emailFinance : '',
                blRelated : "N",
                city : '',
                attachFileGroup : "P",
                isVesselGrp : "N",
                customerShortName : '',
                address1 : '',
                typeofCustomer : 'MLO',
                telOfficeNum : '',
                telexNum : '',
                crLimit : '',
                exchangeRate : '',
                bookingCntctPrsnEmail : '',
                pricingCntctPrsnEmail : '',
                operationsCntctPrsnEmail : '',
                financeCntctPrsnEmail : '',
                faxNum : '',
                customer_category : '',
                creditCustType : "N",
                typeOfCustGrp : "P",
                depositAmt : '',
                companyTypeGrp : "MLO",
                categoryWise : '',
                controllingAgent : '',
                customerVoyageList : [],
                customerCode:'',
                leadStatus:false,
                leadId:'',
                isCharter : "Y",
                edit:false
        };
        
       
        
        /**
         * Dropdown Functionality...........
         */
        var manager = {id:"Manager", text: "Manager"};
        var media = {id:"Media", text: "Media"};
        $scope.getListOfDropdowns = function() {
            $http.get('app/customer/getListOfDropdowns').success(function(data) {
                if (data.success == true) {
                    $scope.customerShortNameList=data.customerNames;
                    $scope.countryList=data.countryList;
                    $scope.currencyList=data.currencyList;
                    $scope.paymentCenterList=data.paymentCenterList;
                    $scope.portList = data.portList;
                    $scope.payerList = data.payerList;              
                    $scope.employeeList = data.employeeList;
                    $scope.referralList = (data.referralList);
                    $scope.referralList.push(manager);
                    $scope.referralList.push(media);
                    
                }
            });
            
            var url = 'app/customer/customerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.customerTypeHeadList = data.customerList;   
                    console.log($scope.customerTypeHeadList);
                }
            }).error(function(data) {
                $scope.customerTypeHeadList = [];
            });
        };
        $scope.getListOfDropdowns();

        /**
         * Fetch the value from auto suggest text box --- 'Customer Name' field
         */
        $scope.fetchSelectedCustomerName = function($model,CustomerMasterData){
            if($scope.customerTypeHeadList.length>0){
                angular.forEach($scope.customerTypeHeadList, function(key,index){
                    if ($model === key.customerName){
                        CustomerMasterData.customerName = key.customerName;    
                    }else{
                        CustomerMasterData.customerName=$model;
                    }  
                })
                  
                
            }else{
                CustomerMasterData.customerName=$model;
            }
            return CustomerMasterData.customerName;
          }
        /**
         * Fetch the value from auto suggest text box --- 'Customer Short Name' field
         */  
     
        $scope.fetchSelectedCustomerShortName = function($model,CustomerMasterData){
            if($scope.customerTypeHeadList.length>0){
                angular.forEach($scope.customerTypeHeadList, function(key,index){
                    if ($model === key.customerShortName){
                        CustomerMasterData.customerShortName = key.customerShortName;    
                    }else{
                        CustomerMasterData.customerShortName=$model;
                    }  
                })
                  
                
            }else{
                CustomerMasterData.customerShortName=$model;
            }
            return CustomerMasterData.customerShortName;
          }
        
        $scope.formatLabel = function(model) {
            for (var i=0; i< $scope.employeeList.length; i++) {
              if (model === $scope.employeeList[i].text)
              {
                  $scope.customComm.assignedTo = $scope.employeeList[i].id;    
                return $scope.employeeList[i].text;
              }
            }
          }
        
      
        
        /**
         * on change - from currency
         */
        $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
            if(oldValue!=value){
                if(value != '' && value!=undefined)
                    $scope.getCurrency(value);
            }
        }, true);
        
        $scope.getCurrency = function(currencyCode) {
            $http({
                url : "app/customer/getCurrency",
                method : "GET",
                params : {
                    "currencyCode" : currencyCode
                }
            }).success(function(data) {
                if(data != "0"){
                    $scope.CustomerMasterData.exchangeRate = data;    
                } else {
                    $scope.CustomerMasterData.exchangeRate = '';
                }          
            });
        };

        /**
         * Save functionality ****************************
         */
        $scope.submit = function(CustomerMasterForm, CustomerMasterData,displayedCollection) {
          CustomerMasterData.customerVoyageList=displayedCollection;
            $scope.Duplicate(CustomerMasterData,CustomerMasterForm);
        };
        $scope.success = function(message, CustomerMasterData) {
            $scope.save($scope.CustomerMasterData,CustomerMasterForm);
        };
        $scope.error = function(message) {
            console.log(sharedProperties.getErrorObject())
            toaster.pop('error', "Please correct the errors", logger.getErrorHtml(sharedProperties.getErrorObject()), 555000, 'trustedHtml');

        };
        $scope.save = function(CustomerMasterData,CustomerMasterForm) {
            debugger;
            
            console.log("entered data");
            console.log( $scope.CustomerMasterData.customerVoyageList);
         $scope.CustomerMasterForm = CustomerMasterForm;
             
        if (new validationService().checkFormValidity($scope.CustomerMasterForm)) {
             
           
                 var name = $scope.CustomerMasterData.customerShortName
            var sname = $scope.CustomerMasterData.customerName
            var nam =    name.toUpperCase();
            var snam =   sname.toUpperCase();
            $scope.CustomerMasterData.customerShortName = nam;
            $scope.CustomerMasterData.customerName = snam;
           
       $http.post('app/vesselapproval/saveCustomer',  $scope.CustomerMasterData).success(function(result) {
              if(result.success){
                    if(!$scope.CustomerMasterData.edit){
                         $scope.CustomerMasterData.customerCode = result.customerCode; 
                        logger.logSuccess("Customer added successfully");
                        ngDialog.close();    
                        
                    } 
              }else{
                    
                    logger.logError("Customer not added");
                    return false;
                }
         

            });
                }
         else {
             toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.CustomerMasterForm.$validationSummary), 555000, 'trustedHtml');
         }
               
        };
        
        $scope.Duplicate = function(CustomerMasterData,CustomerMasterForm) {
            $http.post('app/customer/checkCustomerExist',CustomerMasterData).success(function(result) {
                if(result.success=true){
                    debugger;
                    if(result.isExists  && result.customerNameExists ){
                        logger.logError("Customer Name And Customer Short Name Already Exist");
                    }
                    else if(result.isExists){
                        logger.logError("Customer Short Name Already Exist");
                    }
                    else if(result.customerNameExists){
                        logger.logError("Customer Name Already Exist");
                        }
                    else{
                      
                        $scope.save($scope.CustomerMasterData,CustomerMasterForm);
                    }
                }else{
                    return false;
                }
            }).error(function(response){
                return false;
            });
        };
        

        $scope.cancel = function() {
            ngDialog.close();    
        };
      
});

app.filter('concatCustomerName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.customerName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});
app.filter('concatCustomerShortName', function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.id = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});
app.controller('chStmtTabCtrl', function($scope,$http, $filter,logger,$timeout,utilsService,ngDialog,$rootScope, $injector, $http, $stateParams, $location,   $state, sharedProperties, $window, $modal, toaster, validationService, $compile,$controller){  
    $scope.dayDiff='';
    $scope.split=null;
    $scope.addHireStmtRow = function(){
        var srrno = 0;
            $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length-1].srno;
        if($scope.createExtraRow!=undefined && $scope.createExtraRow!=null && $scope.createExtraRow==true){
            $scope.split="true";
            srrno = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length-1].srno;
        }else{
            srrno = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length-1].srno+1;
        }
        $scope.createExtraRow = false;
        var tmpFromDate='';
        var tmpToDate='';
        
        if($scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length>0){
            tmpFromDate = moment($scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length-1].charter_To_Period, "DD/MM/YYYY HH:mm").add(1, 'm').format("DD/MM/YYYY HH:mm");    
            var charterDtlListTmp = angular.copy($scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean);
            if(tmpFromDate!=null && tmpFromDate!=''&& tmpFromDate!=undefined){
                for(var e=0;e<charterDtlListTmp.length;e++){
                    if(moment(tmpFromDate, "DD/MM/YYYY HH:mm").isBetween(moment(charterDtlListTmp[e].fromDate, "DD/MM/YYYY HH:mm"), moment(charterDtlListTmp[e].toDate, "DD/MM/YYYY HH:mm"), null, '[]')){
                        var swapToDateTmp=moment(tmpFromDate, "DD/MM/YYYY HH:mm").add(15-$scope.dayDiff, 'days').format("DD/MM/YYYY HH:mm");
                        $scope.dayDiff='';
                        swapToDateTmp=moment(swapToDateTmp, "DD/MM/YYYY HH:mm");
                        if(swapToDateTmp.isBetween(moment(charterDtlListTmp[e].fromDate, "DD/MM/YYYY HH:mm"), moment(charterDtlListTmp[e].toDate, "DD/MM/YYYY HH:mm"), null, '[]')){
                            /////date within from and to date////////// 
                             tmpToDate=swapToDateTmp.format("DD/MM/YYYY HH:mm");
                         }else{
                             tmpToDate=charterDtlListTmp[e].toDate;
                             $scope.dayDiff = moment(tmpToDate, "DD/MM/YYYY HH:mm").diff(moment(tmpFromDate, "DD/MM/YYYY HH:mm"),'day')
                             $scope.createExtraRow = true;
                         }
                    }
                }
                if(tmpToDate==''){
                    if($scope.dayDiff!=null && $scope.dayDiff!=undefined && $scope.dayDiff>0 ){
                        tmpToDate = moment(tmpFromDate, "DD/MM/YYYY HH:mm").add(15-$scope.dayDiff, 'days').format("DD/MM/YYYY HH:mm");
                        $scope.dayDiff='';
                    }else{
                        tmpToDate = moment(tmpFromDate, "DD/MM/YYYY HH:mm").add(15, 'days').format("DD/MM/YYYY HH:mm");
                    }
                }
            }
        }
        else{
            var charterDtlListTmp = angular.copy($scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean);
                if(charterDtlListTmp.length>0){
                    tmpFromDate=charterDtlListTmp[0].fromDate;
                    var swapToDateTmp=moment(tmpFromDate, "DD/MM/YYYY HH:mm").add(15, 'days').format("DD/MM/YYYY HH:mm");
                    swapToDateTmp=moment(swapToDateTmp, "DD/MM/YYYY HH:mm");
                    if(swapToDateTmp.isBetween(moment(tmpFromDate, "DD/MM/YYYY HH:mm"), moment(charterDtlListTmp[0].toDate, "DD/MM/YYYY HH:mm"), null, '[]')){
                       /////date within from and to date////////// 
                        tmpToDate=swapToDateTmp.format("DD/MM/YYYY HH:mm");
                    }else{
                        tmpToDate=charterDtlListTmp[0].toDate;
                        $scope.createExtraRow = true;
                    }
                }
        }
        var temp = {
                charterHireCode:$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].charterHireCode,
                charterHireStmtCode:'',
                split:'',
                othersUsed:'',
//                srno:$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length+1,
                srno : srrno,
                days:'',
                tabNo:$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].tabNo,
                vesselApprovalId:'',
                vesselcode:$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].vesselMainCode,
                vesselName:'',
                chartererName:'',
                voucherNo:'',
                charter_From_Period:tmpFromDate,
                charter_To_Period:tmpToDate,
                charter_Amount:'',
                communicationS:'',
                lashingS:'',
                victualingS:'',
                entertainmentS:'',
                other:0,
                gross_amount:'',
                add_comm:'',
                survey:0,
                offhire_bunker:0,
                misc_agency:0,
                net_amount:'',
                remitted_amount:0,
                remitted_date:'',
                formulateCheck : 'F',
                split : $scope.split
            }
        $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.push(temp);
        ///////calculate amount///////
        var locIndex = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.length-1;
     //   $scope.getCharterForStmt($scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[locIndex],locIndex);
        ///////////adding extra row///////////
        if($scope.createExtraRow){
            $scope.addHireStmtRow();
        }
    }
    
    $scope.deleteStmtRow = function(data,trindex){
    ngDialog.openConfirm().then(function() {
        var url = 'app/vesselapproval/deleteStmt?charterHireCode=' + data.charterHireCode + '&charterHireStmtCode=' + data.charterHireStmtCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean.splice(trindex, 1);
                logger.logSuccess("Deleted successfully");
            } else {
                logger.logError("You Can't Delete this Record, Related Data Exist");
            }
        }).error(function(data) {
            logger.logGeneric(data.message, data.type);
            // logger.logSuccess("Error in Delete Vessel Master!");
        });
        console.log('Modal promise resolved. Value: ');
    }, function(reason) {
        console.log('Modal promise rejected. Reason: ', reason);
    });
    }
    
    $scope.getCharterForStmt = function(objCharterHireStmt,trIndexStmt){/*
        var tmpFromDate = moment(objCharterHireStmt.charter_From_Period, "DD/MM/YYYY HH:mm");
        var tmpToDate = moment(objCharterHireStmt.charter_To_Period, "DD/MM/YYYY HH:mm");
       // var dayDiff = tmpToDate.diff(tmpFromDate, 'days')
        var dayDiff =(tmpToDate.diff(tmpFromDate, 'hours'))/24;
//        var range = moment().range(tmpFromDate, tmpToDate);
        if(objCharterHireStmt.formulateCheck=='F'){
        for(var c=0;c<$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean.length;c++){
            var ob = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean[c];
            var obFromDate = moment(ob.fromDate, "DD/MM/YYYY HH:mm");
            var obToDate = moment(ob.toDate, "DD/MM/YYYY HH:mm");
                if(tmpFromDate.isBetween(obFromDate, obToDate, null, '[]') && tmpToDate.isBetween(obFromDate, obToDate, null, '[]')){
                    objCharterHireStmt.charter_Amount = (ob.charterHireAmount*dayDiff).toFixed(2);
                    objCharterHireStmt.communicationS= ((ob.communication*12*dayDiff)/365).toFixed(2);
                    objCharterHireStmt.lashingS =((ob.lashing*12*dayDiff)/365).toFixed(2);
                    objCharterHireStmt.victualingS =((ob.victualing*12*dayDiff)/365).toFixed(2); 
                    objCharterHireStmt.entertainmentS  =((ob.entertainment*12*dayDiff)/365).toFixed(2);
                    objCharterHireStmt.add_comm = ((ob.addComm*ob.charterHireAmount)/100).toFixed(2);
                    $scope.calcDeductionamt(objCharterHireStmt);
                    break;
            } 
//                else if (tmpFromDate.isBetween(obFromDate, obToDate)){
//                
//            }
            else{
//                logger.logError("Date range not matches! Please enter data manually");
            }
        }
        }else if (objCharterHireStmt.formulateCheck=='NF'){
            for(var c=0;c<$scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean.length;c++){
                var ob = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lChaterHireDTLBean[c];
                var obFromDate = moment(ob.fromDate, "DD/MM/YYYY HH:mm");
                var obToDate = moment(ob.toDate, "DD/MM/YYYY HH:mm");
                    if(tmpFromDate.isBetween(obFromDate, obToDate, null, '[]') && tmpToDate.isBetween(obFromDate, obToDate, null, '[]')){
                        objCharterHireStmt.charter_Amount = (ob.charterHireAmount*(dayDiff/2)).toFixed(2);
                        objCharterHireStmt.communicationS= ((ob.communication*12*(dayDiff/2))/365).toFixed(2);
                        objCharterHireStmt.lashingS =((ob.lashing*12*(dayDiff/2))/365).toFixed(2);
                        objCharterHireStmt.victualingS =((ob.victualing*12*(dayDiff/2))/365).toFixed(2); 
                        objCharterHireStmt.entertainmentS  =((ob.entertainment*12*(dayDiff/2))/365).toFixed(2);
                        objCharterHireStmt.add_comm = ((ob.addComm*ob.charterHireAmount)/100).toFixed(2);
                        $scope.calcDeductionamt(objCharterHireStmt);
                        break;
                } 
//                    else if (tmpFromDate.isBetween(obFromDate, obToDate)){
//                    
//                }
                else{
//                    logger.logError("Date range not matches! Please enter data manually");
                }
            }
        }
    */}
    
    /**
     * Save Charter Hire Row
     */
    $scope.saveStmtRow = function(chaterHireStmtBean,subindex) {
        debugger;
        console.log(chaterHireStmtBean);
        console.log("chaterHireStmtBean:::::::::::::::::::");
        console.log(chaterHireStmtBean);
        var prevRowSaveCheck=true;
        var tmpSavList = $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean;
        for(var index=0;index<tmpSavList.length;index++){
            if(tmpSavList[index].charterHireStmtCode == ''){
                if(index!=subindex){
                    prevRowSaveCheck=false;
                    break;
                }else if(index==subindex){
                    prevRowSaveCheck=true;
                    break;
                }
            }
        };
     if(chaterHireStmtBean.charter_From_Period!=null && chaterHireStmtBean.charter_From_Period!='' && chaterHireStmtBean.charter_From_Period!=undefined){
         if(chaterHireStmtBean.charter_To_Period!=null && chaterHireStmtBean.charter_To_Period!='' && chaterHireStmtBean.charter_To_Period!=undefined){
             if(chaterHireStmtBean.net_amount!=null && chaterHireStmtBean.net_amount!='' && chaterHireStmtBean.net_amount!=undefined){
                 if(prevRowSaveCheck){
                     $http.post('app/vesselapproval/saveCharterHireStmtBean', chaterHireStmtBean).success(function(result) {
                         if (result.success) {
                             logger.logSuccess("Saved successfully");
                             $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].lCharterHireStmtBean[subindex]=result.objCharterHireStmtBean;
//                             $timeout(function () {
//                                 $window.location.reload();
//                             },2000)
                         } else {
                             logger.logError("Error.Unable to save");
                             // $state.go('app.operations.postfixture.list');
                         }
                     }).error(function(result) {
                         logger.logError("Error.Unable to save");
                     })
                 }else{
                     logger.logError("Please save previous rows");
                 }
                 }else{
                 logger.logError("Amount is invalid");
             }
         }else{
             logger.logError("Enter To Period!");
         }
    }else{
        logger.logError('Enter From Period!');
    }
    }
    
    $scope.$watch('charterHireHDRDynamicBean.charterHirDynObj[$index].lCharterHireStmtBean[$trIndex1].charter_Amount', function(newValue, oldValue) {
//alert($scope.$index);
//alert($scope.$trIndex1);
        //        if (!utilsService.isUndefinedOrNull(newValue)) {
//            $http.get('app/charterHireMaster/exchangeRate?currencyCode=' + newValue).success(function(result) {
//                $scope.charterHireHDRDynamicBean.charterHirDynObj[$scope.$index].exchangeRate=result;
//            }).error(function(result) {
//                logger.logError("Error.Unable to save");
//            })
//        }
    });
    
});
