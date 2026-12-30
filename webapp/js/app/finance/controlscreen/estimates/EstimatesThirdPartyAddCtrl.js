'use strict';
app.controller('estimatesThirdPartyAddCtrl', function($scope, $rootScope, $http, $location, logger,$controller,$stateParams,$filter,ngDialog) {
    $scope.companyNameEstimates = '';
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.currencyList = [];
    $scope.companyList = [];
    $scope.portList=[];
    
   /* $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

    alert($scope.currentURL);
    alert(window.localStorage.getItem('ivgenerate'));
    alert(localStorage.getItem('isTabOpen'));
    // Check if a tab is already open
    if (localStorage.getItem('isTabOpen') || window.localStorage.getItem('ivgenerate') == $scope.currentURL) {
      // Tab is already open, so close the current tab
      window.close();
      window.location.href = 'error.jsp';
      setTimeout(window.close(), 10);
    } else {
      // Tab is not open, set the flags and continue
      localStorage.setItem('isTabOpen', true);
      window.localStorage.setItem('ivgenerate', $scope.currentURL);

      // Add an event listener to clear the flags when the tab is closed
      window.addEventListener('beforeunload', function () {
        localStorage.removeItem('isTabOpen');
        localStorage.removeItem('ivgenerate');
      });
    }*/
    
    $scope.blockApprove = true;
    $scope.estimates = {
            estimateCode : '',
            vesselCode : '',
            vesselName : '',
            voyageId : '',
            sectorCode : '',
            sectorName:'',
            activity:'',
            vesselOperator:'',
            vesselOpeatorAcctCode:'',
            portCode:'',
            pod:'',
            expectedRvDays : 0,
            actualRvDays : 0,
            currencyCode : 'USD',
            exchangeRate:1,
            companyCode : '',
            entryDate : '',
            currencyName:'',
            companyName:'',
            charterHireCost : 0,
            charterRemarks : '',            
            fuelOilCost:0,
            fuelRemarks:'',            
            gasOilCost : 0,
            gastOilRemarks : '',            
            portCost : 0,
            portRemarks : '',            
            agencyCost : 0,
            agencyRemarks : '',            
            otherCost : 0,
            otherRemarks : '',
            remarks : '',
            status :'',
            voyageCostingStatus:'',
            estimatesStatus:'',
            vesselOwner:'',
            otherCostList:[],
            portCostList:[],
            agencyCostList:[],
            monitoringCostList:[],
            lashCostList:[],
            overtimeCostList:[],
            insuranceCostList:[],
            slotCostList:[],
            thccostList:[],
            deletedEstDtl:[],  
            thcCostList:[],
            ipastevedoringCostList :[],
            slotcostcheckap:false,
            slotcostcheck:false,        
            agentcostcheckap:false,
            agentcostcheck:false,
            monitoringcostcheckap:false,
            monitoringcostcheck:false,
            thccostcheckap:false,
            thciraqcostcheckap:false,
            thccostcheck:false,
            operation:'',
            voyCommenceDt:'',
            voyCompletionDt:'',
            jvDate:'',
            approvedDate:'',
                audiCalCost : 0,
                audiCalCostRemarks :'',
                audicalcostcheckap:false,
                audicalcostcheck : false,
				reeferAllowanceCost: 0,
				reeferAllowanceRemarks: '',  
				reeferAllowancecostcheckap: false,  
				reeferAllowancecostcheck: false, 
                termCost: 0,
                termCostRemarks:'',
                termcalcostcheckap:false,
                ipcostcheck:false,
                termcalcostcheck : false,
                tallyCost: 0,
                tallyCostRemarks:'',
                tallycalcostcheckap:false,
                tallyedicalcostcheckap:false,
                ittchargescalcostcheckap:false,
                lashingunlashingcalcostcheckap:false,
                dardanellescalcostcheckap:false,
                portchangechargecalcostcheckap:false,
                freightTaxListChargecheckap : false,
            	aqabaPortListChargecheckap : false,
                suezcanaltransitchargescalcostcheckap:false,
                restowcostbudgetedcalcostcheckap:false,
                ittcostbudgetedcalcostcheckap:false,
                stateagentemptymonitoringcalcostcheckap:false,
                tsCostPrivateVendorcalcostcheckap:false,
                tallycalcostcheck : false,
                agencymCost: 0,
               
              
                agencyCostRemarks:'',
                lashCost: 0,
                overtimeCost: 0,
                lashCostRemarks:'',
                overtimeCostRemarks:'',
                agencycostcheckap:false,
                agencycostcheck:false,
                lascalcostcheckap:false,
                lascalcostcheck:false,
                overtimecalcostcheckap:false,
                overtimecalcostcheck:false,
                tallyedicalcostcheck : false,
                ittchargescalcostcheck : false,
                lashingunlashingcalcostcheck : false,
                dardanellescalcostcheck : false,
                portchangechargecalcostcheck : false,
                freightTaxListChargecheck : false,
            	aqabaPortListChargecheck : false,
                suezcanaltransitchargescalcostcheck : false,
                restowcostbudgetedcalcostcheck : false,
                ittcostbudgetedcalcostcheck:false,
                stateagentemptymonitoringcalcostcheck : false,
                tsCostPrivateVendorcalcostcheck : false
    };
    
   
    $('#tb_entryDate').datetimepicker({
        format : 'DD/MM/YYYY',  
        defaultDate: new Date()
    });
    var d = new Date();
    var day = d.getDate();
    var month = d.getMonth() + 1;
    var year = d.getFullYear();
    if (day < 10) {
        day = "0" + day;
    }
    if (month < 10) {
        month = "0" + month;
    }
    var date = day + "/" + month + "/" + year;
    $scope.estimates.entryDate=date;
    $scope.isdisabled=false;
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
        if($scope.companydetails.text == 'C0001'){
            $scope.isdisabled=true;
        }
    }).error(function(datas) {
    });
    
   // alert($stateParams.vesselCode);
    //alert($stateParams.voyageId);
    $scope.estimates.vesselCode=$stateParams.vesselCode;
    $scope.estimates.vesselName=$stateParams.vesselName;
    $scope.estimates.voyageId=$stateParams.voyageId;
    $scope.estimates.vesselOwner=$stateParams.vesselOwner;   
    $scope.voyageCostingStatus=$stateParams.voyageCostingStatus;
    $scope.voyageClose = $stateParams.voyageClose;
    $scope.getDropDownValues = function(){
        $http.get('app/invoice/lpo/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            if($scope.estimates.vesselOwner=='Third Party'){
                //$scope.addRow($scope.estimates.otherCostList)
            }
            //$scope.accountListData.push($scope.accountList);
            }).error(function(datas) {
        });
        if($('#form_code_id').val()!=null && $('#form_code_id').val()!=''){
            $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                debugger;
                $scope.tempCompanyList = datas;
                $scope.companyList = datas;
                
                var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
             //   $scope.estimates.companyCode=foundItemDest.id;
                $http.post('app/dashboard/getUserObj').success(function(comdatas){
                 //   $scope.estimates.companyCode=comdatas.companyCode;
                }).error(function(datas){
                    logger.logError("Error");
                });
                $scope.fetchCompany();
               $scope.fetchCompanyCurrency();
                }).error(function(datas) {
            });
        }
        $http.post('app/estimates/add').success(function(resultBean) {
            if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {
                $scope.vesselList = resultBean.vesselList;
                $scope.currencyList = resultBean.currencyList;
               // $scope.companyList = resultBean.companyList;
            }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
     };
    $scope.getDropDownValues();
    
    $scope.fetchCompanyCurrency=function(){
        $scope.$watch('estimates.companyCode', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
                    $scope.companyCurrency=datas.currencyCode;
                    }).error(function(datas) {
                }); 
            }
        });    
    }
    
    
    $scope.fetchCompany=function(){
        $scope.$watch('estimates.voyageId', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.get('app/estimates/getCompanyCode?voyageId='+newValue).success(function(datas) {
                    $scope.estimates.companyCode = datas.estimates.companyCode;
                    $scope.getCompanyName();
                    }).error(function(datas) {
                }); 
            }
        });    
    }
    
    $scope.getCompanyName = function(){
        var obj=$filter('filter')($scope.companyList,{
            id:$scope.estimates.companyCode
        });
        $scope.companyNameEstimates = obj[0].text;
    }

    $scope.openDatePopup = function(opr,method){
        $scope.estimates.operation=opr;
        /*if($scope.estimates.activity=='JV SLOT PURCHASE ACTIVITY' || $scope.estimates.activity=='SLOT PURCHASE OPERATIONS'){
        if($scope.estimates.slotCostList.length > 0){
            angular.forEach($scope.estimates.slotCostList, function(value,key){
                
                if($scope.estimates.slotCostList[key].statusApprove == "false"){
                    $scope.blockApprove = false;
                    logger.logError("Can't approve, there is no valid purchase quote for POL :" + $scope.estimates.slotCostList[key].port + "    &    POD :" + $scope.estimates.slotCostList[key].pod);
                }
            });
        }
        }
                if($scope.blockApprove){     
                    if(method=='approve' || method=='jvpost' || method=='saveapprove'){
                        $scope.estimates.method=method;
                               ngDialog.open({
                           scope : $scope,
                           template : 'estimateacctpostingThirdParty',
                           controller : $controller('estimatesDateCtrlTp', {
                               $scope : $scope
                           }),
                           className : 'ngdialog-theme-plain',
                           showClose : false,
                           closeByDocument : false,
                           closeByEscape : false,
                           preCloseCallback : $scope.getList
                       });
                    }else{
                        $scope.estimates.operation=opr;
                             $scope.saveEstimatesThirdParty(opr);
                    }
                }*/
                
                
                if(method=='approve' || method=='jvpost' || method=='saveapprove'){
                    $scope.estimates.method=method;
                           ngDialog.open({
                       scope : $scope,
                       template : 'estimateacctpostingThirdParty',
                       controller : $controller('estimatesDateCtrlTp', {
                           $scope : $scope
                       }),
                       className : 'ngdialog-theme-plain',
                       showClose : false,
                       closeByDocument : false,
                       closeByEscape : false,
                       preCloseCallback : $scope.getList
                   });
                }else{
                    $scope.estimates.operation=opr;
                         $scope.saveEstimatesThirdParty(opr);
                }
       }
    
    $scope.saveEstimates = function(opr){
        debugger;
        console.log("Estimate save data");
        $scope.estimates.entryDate = $('#entryDate').val();
        $scope.estimates.operation=opr;
        console.log($scope.estimates);
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
        }else if($scope.estimates.entryDate==''){
            logger.logError("Please select entry date");
        }else{        
        if($scope.isEdit==false){
            $http.post('app/estimatesthirdparty/save',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Saved Successfully.");
                    if(resultBean.code!='' && opr=='Approve'){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateThirdPartyList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Save");
            });
        }else{
            $http.post('app/estimates/update',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Updated Successfully.");
                    if(resultBean.code!=''  && opr=='Approve'){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateThirdPartyList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Update");
            });
        }
        }
        
    };
    
    $scope.approveEstimates = function(){
        console.log("Estimate Approve data");
        $scope.estimates.entryDate = $('#entryDate').val();
        console.log($scope.estimates); 
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
        }else   if($scope.estimates.entryDate==''){
            logger.logError("Entry date is empty unable to approve!");
        }else{   
            $http.post('app/estimates/approve',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Approved Successfully.");
                    if(resultBean.code!='' ){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateThirdPartyList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Approve");
            });
        }
    };
    $scope.approveThirdPartyEstimates = function(opr){
        console.log("Estimate Approve data");
        $scope.estimates.entryDate = $('#entryDate').val();
        console.log($scope.estimates);
        
        var i=1;
        var errorMsg='';
        var otherCostValid=false;
        angular.forEach($scope.estimates.otherCostList, function(otherCost){         
            if(otherCost.accountHeadCode=='' || otherCost.accountHeadCode==null || otherCost.accountHeadCode==undefined){
                otherCostValid=true;
                errorMsg+='Row-'+i+" Dr.Account should be mandatory <br>";
            }
            if(otherCost.crAccountHeadCode=='' || otherCost.crAccountHeadCode==null || otherCost.crAccountHeadCode==undefined){
                otherCostValid=true;
                errorMsg+='Row-'+i+" Cr.Account should be mandatory <br>";
            }
             if(otherCost.otherRemarks=='' || otherCost.otherRemarks==null || otherCost.otherRemarks==undefined){
                 otherCostValid=true;
                 errorMsg+='Row-'+i+" Other Remarks should be mandatory <br>";
             }
            if(otherCost.accountHeadCode== '20050001' || otherCost.accountHeadCode== '20050002' || otherCost.accountHeadCode== '20050003' || otherCost.accountHeadCode== '20050004' ||
                    otherCost.accountHeadCode== '20050005' || otherCost.accountHeadCode== '20050017' || otherCost.accountHeadCode== '20050026' || otherCost.accountHeadCode== '20050031'){
                    if(otherCost.port=='' || otherCost.port==null || otherCost.port==undefined){
                        otherCostValid=true;
                        errorMsg+='Row-'+i+" POL should be mandatory <br>";
                    } 
                }
            i=i+1;
        });
        
        
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
        }else if($scope.estimates.entryDate==''){
            logger.logError("Entry date is empty unable to approve!");
        }else if(otherCostValid){
            logger.logError(errorMsg);
        }else{   
            $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
            if(resultBean.success){
                $http.post('app/estimates/approveThirdParty',$scope.estimates).success(function(resultBean) {
                    if (resultBean.success) {
                        logger.logSuccess("Estimates Approved Successfully.");
                        //alert(resultBean.code);
                        if(resultBean.code!=''){
                            var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                            var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                            wnd.print();   
                        }
                        $location.path("/controlscreen/estimateThirdPartyList");
                    } else {
                        logger.logError(resultBean.message);
                    }
                }).error(function(data) {
                    logger.logError("Unable to Approve");
                });  
            } else {
                logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
            }
        }).error(function(data) {
            logger.logError("Unable to Approve");
        });
            
        }
    };
    
    var frmData = new FormData();
    var filepaths;
    var dataFiles;
    $scope.saveEstimatesThirdParty = function(opr){
        console.log("Estimate save data");
        $scope.estimates.entryDate = $('#entryDate').val();
        $scope.estimates.operation=opr;
        console.log($scope.estimates);
        
        
        var i=1;
        var errorMsg='';
        var otherCostValid=false;
        angular.forEach($scope.estimates.otherCostList, function(otherCost){         
            if(otherCost.accountHeadCode=='' || otherCost.accountHeadCode==null || otherCost.accountHeadCode==undefined){
                otherCostValid=true;
                errorMsg+='Row-'+i+" Dr.Account should be mandatory <br>";
            }
            if(otherCost.crAccountHeadCode=='' || otherCost.crAccountHeadCode==null || otherCost.crAccountHeadCode==undefined){
                otherCostValid=true;
                errorMsg+='Row-'+i+" Cr.Account should be mandatory <br>";
            }
             if(otherCost.otherRemarks=='' || otherCost.otherRemarks==null || otherCost.otherRemarks==undefined){
                 otherCostValid=true;
                 errorMsg+='Row-'+i+" Other Remarks should be mandatory <br>";
             }
            if(otherCost.accountHeadCode== '20050001' || otherCost.accountHeadCode== '20050002' || otherCost.accountHeadCode== '20050003' || otherCost.accountHeadCode== '20050004' ||
                    otherCost.accountHeadCode== '20050005' || otherCost.accountHeadCode== '20050017' || otherCost.accountHeadCode== '20050026' || otherCost.accountHeadCode== '20050031'){
                    if(otherCost.port=='' || otherCost.port==null || otherCost.port==undefined){
                        otherCostValid=true;
                        errorMsg+='Row-'+i+" POL should be mandatory <br>";
                    } 
                }
            i=i+1;
        });
        
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
        }else if($scope.estimates.entryDate==''){
            logger.logError("Please select entry date");
        }else if(otherCostValid){
            logger.logError(errorMsg);
        }else{        
        if($scope.isEdit==false){
            $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
                if(resultBean.success){
            $http.post('app/estimates/saveThirdParty',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Saved Successfully.");
                    if(resultBean.code!='' && opr=='Approve'){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    
                    
                    // file upload
                    angular.forEach($scope.files, function(files, index) {
                         
                         dataFiles = files;        
                                                                       
                         frmData.append("file", dataFiles);                                 
                         frmData.append("agentCorrectionId", resultBean.estimateCode);
                    
                         
                     });
                    
                    $.ajax({
                        type : "POST",
                        url : "app/estimates/saveuploadfile",
                        data : frmData,
                        contentType : false,
                        processData : false,
                        success : function(result) {
                            if (result.success == true) {  
                                
                                logger.logSuccess("File uploaded successfully");
                            }
                            
                        }
                    
                    });
                    
                    
                    
                    $location.path("/controlscreen/estimateThirdPartyList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Save");
            });
                } else {
                    logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
                }
            }).error(function(data) {
                logger.logError("Unable to Approve");
            });
        }else{
            $http.post('app/estimates/updateThirdParty',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Updated Successfully.");
                    if(resultBean.code!='' && opr=='Approve'){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    
                    // update file upload
                    
                    for(var i=0;i<$scope.estimates.files.length;i++){
                       var estimateCode =  $scope.estimates.estimateCode;
                       if($scope.estimates.files[i].filename != null){
                           dataFiles = $scope.files[i];        
                           filepaths = $scope.estimates.files[i];                                                 
                           frmData.append("file", dataFiles);                                 
                           frmData.append("agentCorrectionId", estimateCode);
                           frmData.append("titlePath", filepaths);
                       }else{
                           filepaths = $scope.estimates.files[i];                             
                           frmData.append("titlePath", filepaths);
                           frmData.append("agentCorrectionId", estimateCode);
                           
                       }
                  }
                   
                   $.ajax({
                       type : "POST",
                       url : "app/estimates/updateuploadfile",
                       data : frmData,
                       contentType : false,
                       processData : false,
                       success : function(result) {
                           if (result.success == true) {  
                               
                               logger.logSuccess("File uploaded successfully");
                           }
                           
                       }
                   
                   });
                    
                    $location.path("/controlscreen/estimateThirdPartyList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Update");
            });
        }
        }
        
    };
    
    
    $scope.$watch('estimates.vesselCode', function(newValue, oldValue) {
        $scope.estimates.sectorName = ''
        $scope.estimates.sectorCode = ''
        $scope.voyageList = [];
        if(newValue != ''){
            if($scope.estimates.vesselCode!=null && $scope.estimates.vesselCode!=''){
            $scope.getVoyage($scope.estimates.vesselCode);
            }
        }
    });
    
    $scope.jvcostAccountPosting =function(){
        if(($scope.estimates.agentcostcheck == undefined || $scope.estimates.agentcostcheck ==false) &&
                ($scope.estimates.monitoringcostcheck == undefined || $scope.estimates.monitoringcostcheck ==false) &&
                ($scope.estimates.slotcostcheck == undefined || $scope.estimates.slotcostcheck ==false) && 
                ($scope.estimates.thccostcheck == undefined || $scope.estimates.thccostcheck ==false) &&
                ($scope.estimates.audicalcostcheck == undefined || $scope.estimates.audicalcostcheck ==false) &&
				($scope.estimates.reeferAllowancecostcheck == undefined || $scope.estimates.reeferAllowancecostcheck ==false) &&
                ($scope.estimates.termcalcostcheck == undefined || $scope.estimates.termcalcostcheck ==false) &&
                ($scope.estimates.tallycalcostcheck == undefined || $scope.estimates.tallycalcostcheck ==false) &&
                ($scope.estimates.tallyedicalcostcheck == undefined || $scope.estimates.tallyedicalcostcheck ==false) &&
                ($scope.estimates.ittchargescalcostcheck == undefined || $scope.estimates.ittchargescalcostcheck ==false) &&
                ($scope.estimates.lashingunlashingcalcostcheck == undefined || $scope.estimates.lashingunlashingcalcostcheck ==false) &&
                ($scope.estimates.dardanellescalcostcheck == undefined || $scope.estimates.dardanellescalcostcheck ==false) &&
                ($scope.estimates.portchangechargecalcostcheck == undefined || $scope.estimates.portchangechargecalcostcheck ==false) &&
                ($scope.estimates.freightTaxListChargecheck == undefined || $scope.estimates.freightTaxListChargecheck ==false) &&
           		($scope.estimates.aqabaPortListChargecheck == undefined || $scope.estimates.aqabaPortListChargecheck ==false) &&
                ($scope.estimates.suezcanaltransitchargescalcostcheck == undefined || $scope.estimates.suezcanaltransitchargescalcostcheck ==false) &&
                ($scope.estimates.restowcostbudgetedcalcostcheck == undefined || $scope.estimates.restowcostbudgetedcalcostcheck ==false) &&
                ($scope.estimates.ittcostbudgetedcalcostcheck == undefined || $scope.estimates.ittcostbudgetedcalcostcheck ==false) &&
                ($scope.estimates.stateagentemptymonitoringcalcostcheck == undefined || $scope.estimates.stateagentemptymonitoringcalcostcheck ==false) &&
                ($scope.estimates.tsCostPrivateVendorcalcostcheck == undefined || $scope.estimates.tsCostPrivateVendorcalcostcheck ==false) &&
                ($scope.estimates.lascalcostcheck == undefined || $scope.estimates.lascalcostcheck ==false) &&
                ($scope.estimates.overtimecalcostcheck == undefined || $scope.estimates.overtimecalcostcheck ==false) &&
                ($scope.estimates.agencycostcheck == undefined || $scope.estimates.agencycostcheck ==false)
                ($scope.estimates.ipcostcheck == undefined || $scope.estimates.ipcostcheck ==false)){
                 logger.logError("Please select cost to generate JV");
                 return  ;
             }
                 var totalamount=0;
                 if($scope.estimates.slotcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.slotCostTotal);
                 }  if($scope.estimates.agentcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.agentCostTotal) ;
                 } if($scope.estimates.monitoringcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.monitoringCostTotal) ;    
                 } if($scope.estimates.thccostcheck==true){
                     totalamount=totalamount+parseFloat($scope.thcCostTotal) ;
                 }
                 if($scope.estimates.audicalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.audiCalCost);
                 }
				 if($scope.estimates.reeferAllowancecostcheck==true){
				     totalamount=totalamount+parseFloat($scope.reeferAllowanceCost);
				 }
                 if($scope.estimates.termcalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.termCostTotal);
                 }
                 
                 if($scope.estimates.tallycalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.tallyCostTotal);
                 }
                 
                 if($scope.estimates.tallyedicalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.tallyEdiCostTotal);
                 }
                 
                 if($scope.estimates.ittchargescalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.ittChargesCostTotal);
                 }
                 
                 if($scope.estimates.lashingunlashingcalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.lashingUnlashingTotal);
                 }
                 
                 if($scope.estimates.dardanellescalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.dardanellesTotal);
                 }
                 
                 if($scope.estimates.portchangechargecalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.portChangeChargeTotal);
                 }
                 
                 if($scope.estimates.freightTaxListChargecheck==true){
                	totalamount=totalamount+parseFloat($scope.freightTaxChargeTotal);
            	 }
             	if($scope.estimates.aqabaPortListChargecheck==true){
                 	totalamount=totalamount+parseFloat($scope.aqabaCostChargeTotal);
            	} 
                 if($scope.estimates.suezcanaltransitchargescalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.suezCanalTransitChargesTotal);
                 }
                 
                 if($scope.estimates.restowcostbudgetedcalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.reStowCostBudgetedTotal);
                 }
                 
                 if($scope.estimates.ittcostbudgetedcalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.ittCostBudgetedTotal);
                 }
                 
                 if($scope.estimates.stateagentemptymonitoringcalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.stateAgentEmptyMonitoringTotal);
                 }
				if ($scope.estimates.tsCostPrivateVendorcalcostcheck == true) {
					totalamount = totalamount + parseFloat($scope.tsCostPrivateVendorTotal);
				}
                 
                 if($scope.estimates.agencycostcheck==true){
                     totalamount=totalamount+parseFloat($scope.agencyCostTotal);
                 }
                 if($scope.estimates.lascalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.lashCostTotal);
                 }
                 if($scope.estimates.overtimecalcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.overtimeCostTotal);
                 }
                 if($scope.estimates.ipcostcheck==true){
                     totalamount=totalamount+parseFloat($scope.ipCostTotal) ;
                 }
                 angular.forEach($scope.estimates.otherCostList, function(value, key){
                     
                     if(value.otherCostTotal != undefined && value.otherCostTotal==true){
                         totalamount=totalamount+parseFloat(value.bcAmount);
                     } 
                      
                 });
         
        
         
         $http.post('app/jointvoureport/jvallocation?voyage='+$scope.estimates.voyageId+'&amount='+totalamount+'&jvDate='+$scope.estimates.jvDate).success(function(resultBean) {
             if(resultBean.success==true){
                 logger.logSuccess(resultBean.message);
                 if(resultBean.code!=''){
                     var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                     var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                     wnd.print();   
                 }
             }else{
                 logger.logError(resultBean.message);
             }
        
         }).error(function(data) {
             console.log("data" + data);
         });
     }
         
     $scope.excel=function(){  
         
         $scope.jvcost={
                 voyage:''
         }
         $scope.jvcost.voyage=$scope.estimates.voyageId;
        
         
          
         var d = new Date();
         var n = d.getMinutes();
         var s = d.getSeconds();
         var mon=Number(d.getMonth())+1;
         var day=d.getDate();
         var yr=d.getFullYear();
         var ms=d.getMilliseconds();
         
         $scope.filename="JvCost-"+$scope.estimates.voyageId+""+n+""+s+""+ms+".xlsx";
         
         $scope.jvcost.filename="JvCost-"+$scope.estimates.voyageId+""+n+""+s+""+ms;
         $scope.obj={
                 bean:$scope.jvcost
         };
         
         $http.post("app/jointvoureport/excel",$scope.obj).success(function(response) {
          /*   if(response.success==false){
                 logger.logError(response.message);
             }
             */
             $('#exportXl').remove();
             $('.btn-info').append('<div id="exportXl"></div>');
           var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                 
                    $('#exportXl').append(file);
                    $("#tbExcelExport").bind('click', function() {
                    });
                    $('#tbExcelExport').simulateClick('click');

             }).error(function(result) {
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
    
    $scope.getVoyage = function(){
        $http.get('app/commonUtility/voyageList?vesselCode=' + $scope.estimates.vesselCode).success(function(resultBean) {
            /*if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {*/
                $scope.voyageList = resultBean;
          //  }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
    };
    
    $scope.$watch('estimates.voyageId', function(newValue, oldValue) {
        $scope.estimates.sectorName = ''
        $scope.estimates.sectorCode = ''
        $scope.portList=[];
       
        if(newValue != ''){
            
      
           
            if($scope.operation=='view'){
               
               $scope.getVoyageDetailsView(); 
               $scope.getPort();
           
           }else{
               
               $scope.getVoyageDetails();
               $scope.getPort();
           }
           
        }
    });
    $scope.getPort = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
        $http.post('app/estimates/port',$scope.estimates.voyageId).success(function(result) {
            $scope.portList=result; 
           
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
        }
    };
    
    $scope.refreshCosting = function() {
       var  msg=false;
            var url ='app/estimatesthirdparty/refresh?voyage='+$scope.estimates.voyageId;
            $http.get(url).success(function(datass) {
                debugger;
             if (datass.success == true) {
                 $scope.calledit();
                $scope.getVoyageDetails1();
                logger.logSuccess("Refreshed successfully!");
            }else {
                $scope.calledit();
                $scope.getVoyageDetails1();
                logger.logSuccess("Refreshed successfully!");
            }
            }).error(function(data) {
                $scope.calledit();
                $scope.getVoyageDetails1();
           //     logger.logError("Please try again later.");
            });
            return msg;
    }
    $scope.getVoyageDetails = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
              $scope.refreshCosting();
          // $scope.getVoyageDetails1();
        }
        
        }
    
    
    $scope.getVoyageDetailsView = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
             // $scope.refreshCosting();
            $scope.getVoyageDetails1View();
        }
        
        }
    $scope.getVoyageDetails1 = function(){
       if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
 
        $http.post('app/estimates/voyagedetailsNew1?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit).success(function(resultBean) {
            
            console.log("estimate third party all cost");
            console.log(resultBean);
            if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {
                console.log("after set calling watch");
                $scope.estimates.sectorName = resultBean.estimates.sectorName;
                $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                $scope.estimates.activity = resultBean.estimates.activity;
                $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                
                if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                    $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
               }else{
               $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
               $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
               $scope.estimates.portSequence= resultBean.estimates.portSequence;
               $scope.estimates.port= resultBean.estimates.port;

               }

			   if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
			        $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
			   }else{
				   $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
				   $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
			   }
                
                /*if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
                    $scope.estimates.termCost =  $scope.estimates.termCost ;
               }else{
               $scope.estimates.termCost = resultBean.estimates.termCost;
               $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;

               }
                
                if($scope.estimates.tallyApprovedDt != "" && $scope.estimates.tallyApprovedDt != null ){
                    $scope.estimates.tallyCost =  $scope.estimates.tallyCost ;
               }else{
               $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
               $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;

               }
                
                if($scope.estimates.agencyApprovedDt != "" && $scope.estimates.agencyApprovedDt != null ){
                    $scope.estimates.agencymCost =  $scope.estimates.agencymCost ;
               }else{
               $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
               $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;

               }*/
                console.log('slot cost list - 1');
                console.log($scope.estimates.slotCostList);
                $scope.getonloadslotdtl();
               if(!$scope.isEdit){     
                    $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                    $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                    $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                    $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                    $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                    $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                    $scope.estimates.portCost= resultBean.estimates.portCost;
                    $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                    $scope.estimates.portCostList=resultBean.portCostList;
                    $scope.estimates.agencyCostList=resultBean.agencyCostList;
                    $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                    $scope.estimates.thcCostList=resultBean.thcCostList;
                    $scope.estimates.ipastevedoringCostList=resultBean.ipastevedoringCostList;
                    $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                    $scope.estimates.termCostList=resultBean.termCostList;
                    $scope.estimates.tallyCostList=resultBean.tallyCostList;
                    $scope.estimates.tallyEdiCostList=resultBean.tallyEdiCostList;
                    $scope.estimates.ittChargesCostList=resultBean.ittChargesCostList;
                    $scope.estimates.lashingUnlashingList=resultBean.lashingUnlashingList;
                    $scope.estimates.dardanellesList=resultBean.dardanellesList;
                    $scope.estimates.portChangeChargeList=resultBean.portChangeChargeList;
                    $scope.estimates.suezCanalTransitChargesList=resultBean.suezCanalTransitChargesList;
                    $scope.estimates.reStowCostBudgetedList=resultBean.reStowCostBudgetedList;
                    $scope.estimates.ittCostBudgetedList=resultBean.ittCostBudgetedList;
                    $scope.estimates.stateAgentEmptyMonitoringList=resultBean.stateAgentEmptyMonitoringList;
                    $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                    $scope.estimates.lashCostList=resultBean.lashCostList;
                    $scope.estimates.overtimeCostList=resultBean.overtimeCostList;

                    $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                    $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;

					$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					$scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;					
                    
                    $scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					$scope.estimates.aqabaPortListChargeList = resultBean.aqabaPortListChargeList;
					$scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                    
                   /* $scope.estimates.termCost = resultBean.estimates.termCost;
                    $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                    
                    $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                    $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                    
                    $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                    $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                    console.log('slot cost list');
                    console.log($scope.estimates.slotCostList);
                    $scope.estimates.slotCostList = resultBean.slotCostList;
                    $scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                    $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;
      
                    
                    console.log("Port cost");
                    console.log(resultBean);
                    $scope.getonloadslotdtl();
                }
               console.log('slot cost list - 2');
               console.log($scope.estimates.slotCostList);
               console.log('slot cost list - resultbean');
               console.log(resultBean.slotCostList);
               $scope.checkAll($scope.estimates.vesselOperator);
                $scope.totalCal('','all');
            }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
        $scope.getonloadslotdtl();
       }
       
    };
    
    
    $scope.getVoyageDetails1View = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
  
         $http.post('app/estimates/voyagedetailsView?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit).success(function(resultBean) {
             
             console.log("estimate third party all cost");
             console.log(resultBean);
             if (resultBean.success == false) {
                 logger.logError(resultBean.message);
             } else {
                 console.log("after set calling watch");
                 $scope.estimates.sectorName = resultBean.estimates.sectorName;
                 $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                 $scope.estimates.activity = resultBean.estimates.activity;
                 $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                 $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                 $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                 $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                 
                 if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                     $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                }else{
                $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                $scope.estimates.portSequence= resultBean.estimates.portSequence;
                $scope.estimates.port= resultBean.estimates.port;

                }

				if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
				     $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
				}else{
				   $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
				   $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
				}
                 
              /*   console.log($scope.estimates.slotCostList);
                 $scope.estimates.slotCostList=resultBean.slotCostList;*/
                 
                 /*if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
                     $scope.estimates.termCost =  $scope.estimates.termCost ;
                }else{
                $scope.estimates.termCost = resultBean.estimates.termCost;
                $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;

                }
                 
                 if($scope.estimates.tallyApprovedDt != "" && $scope.estimates.tallyApprovedDt != null ){
                     $scope.estimates.tallyCost =  $scope.estimates.tallyCost ;
                }else{
                $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;

                }
                 
                 if($scope.estimates.agencyApprovedDt != "" && $scope.estimates.agencyApprovedDt != null ){
                     $scope.estimates.agencymCost =  $scope.estimates.agencymCost ;
                }else{
                $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;

                }*/
                 console.log('slot cost list - 1');
                 console.log($scope.estimates.slotCostList);
                $scope.getonloadslotdtl();
                if(!$scope.isEdit){     
                     $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                     $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                     $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                     $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                     $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                     $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                     $scope.estimates.portCost= resultBean.estimates.portCost;
                     $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                     $scope.estimates.portCostList=resultBean.portCostList;
                     $scope.estimates.agencyCostList=resultBean.agencyCostList;
                     $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                     $scope.estimates.thcCostList=resultBean.thcCostList;
                     $scope.estimates.ipastevedoringCostList=resultBean.ipastevedoringCostList;
                     $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                     $scope.estimates.termCostList=resultBean.termCostList;
                     $scope.estimates.tallyCostList=resultBean.tallyCostList;
                     $scope.estimates.tallyEdiCostList=resultBean.tallyEdiCostList;
                     $scope.estimates.ittChargesCostList=resultBean.ittChargesCostList;
                     $scope.estimates.lashingUnlashingList=resultBean.lashingUnlashingList;
                     $scope.estimates.dardanellesList=resultBean.dardanellesList;
                     $scope.estimates.portChangeChargeList=resultBean.portChangeChargeList;
                     $scope.estimates.suezCanalTransitChargesList=resultBean.suezCanalTransitChargesList;
                     $scope.estimates.reStowCostBudgetedList=resultBean.reStowCostBudgetedList;
                     $scope.estimates.ittCostBudgetedList=resultBean.ittCostBudgetedList;
                     $scope.estimates.stateAgentEmptyMonitoringList=resultBean.stateAgentEmptyMonitoringList;
                     $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                     $scope.estimates.lashCostList=resultBean.lashCostList;
                     $scope.estimates.overtimeCostList=resultBean.overtimeCostList;

                     $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                     $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;

					 $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					 $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
                     
                     $scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					 $scope.estimates.aqabaPortListChargeList = resultBean.aqabaportListChargeList;
					 $scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                     
                    /* $scope.estimates.termCost = resultBean.estimates.termCost;
                     $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                     
                     $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                     $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                     
                     $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                     $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                     console.log('slot cost list');
                     console.log($scope.estimates.slotCostList);
                     $scope.estimates.slotCostList=resultBean.slotCostList;
                     $scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                     $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;
       
                     
                     console.log("Port cost");
                     console.log(resultBean);
                     $scope.getonloadslotdtl();
                 }
                console.log('slot cost list - 2');
                console.log($scope.estimates.slotCostList);
                console.log('slot cost list - resultbean');
                console.log(resultBean.slotCostList);
                $scope.checkAll($scope.estimates.vesselOperator);
                 $scope.totalCal('','all');
             }
         }).error(function(data) {
             logger.logError("Please try again later.");
         });
       //  $scope.getonloadslotdtl();
        }
        
     };
    
 
    $scope.cancel = function() {
        $location.path("/controlscreen/estimateThirdPartyList");
  };
  
  $scope.checkEmpty=function(obj){
     
      if(obj=='' || obj==null || isNaN(obj) || obj==undefined){
          alert(obj);
          $scope.obj=0;
      }
  }
  
  $scope.totalCal = function(costType,all) {
      $scope.agentCostTotal=0;$scope.monitoringCostTotal=0;$scope.slotCostTotal=0;$scope.otherCostTotal=0;$scope.thcCostTotal=0;$scope.audiCalCost=0;$scope.reeferAllowanceCost = 0;$scope.termCost=0;$scope.tallyCost=0;$scope.tallyEdiCostTotal=0;$scope.ittChargesCostTotal=0;$scope.lashingUnlashingTotal=0;$scope.dardanellesTotal=0;$scope.portChangeChargeTotal=0;$scope.stateAgentEmptyMonitoringTotal=0;$scope.freightTaxChargeTotal=0;$scope.aqabaCostChargeTotal=0;$scope.suezCanalTransitChargesTotal=0;$scope.reStowCostBudgetedTotal=0;$scope.ittCostBudgetedTotal=0;$scope.agencymCost=0;$scope.overtimeCostTotal=0;$scope.lashCostTotal=0;$scope.ipCostTotal=0,$scope.tsCostPrivateVendorTotal=0;
      var pcTotal=0,acTotal=0,mfeeTotal=0,icTotal=0,ocTotal=0,bunkerCostTot=0,scTotal=0,thcTotal=0,tallEdiTotal=0,ittChargeTotal=0,lashUnlashTotal=0,dardanellesChargeTotal=0,portChangeChargeFeeTotal=0,stateAgentEmptyMonitoringFeeTotal=0,freightTaxChargeFeeTotal=0,aqabaCostChargeFeeTotal=0,suezCanalTransitChargesFeeTotal=0,reStowCostBudgetedFeeTotal=0,ittCostBudgetedFeeTotal=0,tecTotal=0,tallTotal=0,agecnyTotal=0,lashTotal=0,overtimeTotal=0,ipTotal=0,tsCostPrivateVendorFeeTotal=0;
      if(costType=='bunker' || all=='all'){
          //alert(isNaN($scope.estimates.gasOilCost));
          $scope.bunkerCostTotal=parseFloat((($scope.estimates.gasOilCost=='')?0:$scope.estimates.gasOilCost) )+parseFloat(($scope.estimates.fuelOilCost=='')?0:$scope.estimates.fuelOilCost);
      }
      
      
      if(costType=='misc' || all=='all'){
          $scope.audiCalCost=parseFloat(($scope.estimates.audiCalCost=='')?0:$scope.estimates.audiCalCost);
                }
	  if(costType=='reeferAllowance' || all=='all'){
	      $scope.reeferAllowanceCost=parseFloat(($scope.estimates.reeferAllowanceCost=='')?0:$scope.estimates.reeferAllowanceCost) ;
	  }
      
      if(costType=='port' || all=='all'){
          angular.forEach($scope.estimates.portCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  pcTotal=pcTotal+parseFloat(0);
             }else{
                 pcTotal=pcTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.portCostTotal=pcTotal;
      }
      
      if(costType=='agent' || all=='all'){
          angular.forEach($scope.estimates.agencyCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  acTotal=acTotal+parseFloat(0);
             }else{
                 acTotal=acTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.agentCostTotal=acTotal;
      }
      
      if(costType=='Agency Monitoring Fee' || all=='all'){
          angular.forEach($scope.estimates.monitoringCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  mfeeTotal=mfeeTotal+parseFloat(0);
             }else{
                 mfeeTotal=mfeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.monitoringCostTotal=mfeeTotal;
      }
      
      if(costType=='term' || all=='all'){
          angular.forEach($scope.estimates.termCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  tecTotal=tecTotal+parseFloat(0);
             }else{
                 tecTotal=tecTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.termCostTotal=tecTotal;
      }
      
      
      
      
      if(costType=='tally' || all=='all'){
          angular.forEach($scope.estimates.tallyCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  tallTotal=tallTotal+parseFloat(0);
             }else{
                 tallTotal=tallTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.tallyCostTotal=tallTotal;
      }
      
      if(costType=='tally edi' || all=='all'){
          angular.forEach($scope.estimates.tallyEdiCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  tallEdiTotal=tallEdiTotal+parseFloat(0);
             }else{
                 tallEdiTotal=tallEdiTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.tallyEdiCostTotal=tallEdiTotal;
      }
      
     // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT) 
      
      if(costType=='itt charges' || all=='all'){
          angular.forEach($scope.estimates.ittChargesCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  ittChargeTotal=ittChargeTotal+parseFloat(0);
             }else{
                 ittChargeTotal=ittChargeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.ittChargesCostTotal = ittChargeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost) 
      
      if(costType=='lashing unlashing' || all=='all'){
          angular.forEach($scope.estimates.lashingUnlashingList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  lashUnlashTotal=lashUnlashTotal+parseFloat(0);
             }else{
                 lashUnlashTotal=lashUnlashTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.lashingUnlashingTotal = lashUnlashTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost) 
      
      if(costType=='dardanelles' || all=='all'){
          angular.forEach($scope.estimates.dardanellesList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  dardanellesChargeTotal=dardanellesChargeTotal+parseFloat(0);
             }else{
                 dardanellesChargeTotal=dardanellesChargeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.dardanellesTotal = dardanellesChargeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR PORT CHANGE CHARGES (Port tariff - THLCH _ PCC)
      
      if(costType=='port change charge' || all=='all'){
          angular.forEach($scope.estimates.portChangeChargeList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  portChangeChargeFeeTotal=portChangeChargeFeeTotal+parseFloat(0);
             }else{
                 portChangeChargeFeeTotal=portChangeChargeFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.portChangeChargeTotal = portChangeChargeFeeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
      
      if(costType=='state agent empty monitoring' || all=='all'){
          angular.forEach($scope.estimates.stateAgentEmptyMonitoringList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
            	  stateAgentEmptyMonitoringFeeTotal=stateAgentEmptyMonitoringFeeTotal+parseFloat(0);
             }else{
            	 stateAgentEmptyMonitoringFeeTotal=stateAgentEmptyMonitoringFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.stateAgentEmptyMonitoringTotal = stateAgentEmptyMonitoringFeeTotal;
      }
      
      // END
      
      //ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
      
      if(costType=='T/S COST FOR PRIVATE VENDOR' || all=='all'){
          angular.forEach($scope.estimates.tsCostPrivateVendorList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
            	  tsCostPrivateVendorFeeTotal=tsCostPrivateVendorFeeTotal+parseFloat(0);
             }else{
            	 tsCostPrivateVendorFeeTotal=tsCostPrivateVendorFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.tsCostPrivateVendorTotal = tsCostPrivateVendorFeeTotal;
      }
      
      //END T/S COST FOR PRIVATE VENDOR
      
      // ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve_Charges)
      
      if(costType=='Freight Tax' || all=='all'){
          angular.forEach($scope.estimates.freightTaxListChargeList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  freightTaxChargeFeeTotal=freightTaxChargeFeeTotal+parseFloat(0);
             }else{
                 freightTaxChargeFeeTotal=freightTaxChargeFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.freightTaxChargeTotal = freightTaxChargeFeeTotal;
      }
      
      // END
      
        // ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)
      
      if(costType=='AQABA Cost' || all=='all'){
          angular.forEach($scope.estimates.aqabaPortListChargeList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  aqabaCostChargeFeeTotal=aqabaCostChargeFeeTotal+parseFloat(0);
             }else{
                 aqabaCostChargeFeeTotal=aqabaCostChargeFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.aqabaCostChargeTotal = aqabaCostChargeFeeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
      
      if(costType=='suez canal transit charges' || all=='all'){
          angular.forEach($scope.estimates.suezCanalTransitChargesList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  suezCanalTransitChargesFeeTotal=suezCanalTransitChargesFeeTotal+parseFloat(0);
             }else{
                 suezCanalTransitChargesFeeTotal=suezCanalTransitChargesFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.suezCanalTransitChargesTotal = suezCanalTransitChargesFeeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)
      
      if(costType=='re-stow cost(budgeted)' || all=='all'){
          angular.forEach($scope.estimates.reStowCostBudgetedList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  reStowCostBudgetedFeeTotal=reStowCostBudgetedFeeTotal+parseFloat(0);
             }else{
                 reStowCostBudgetedFeeTotal=reStowCostBudgetedFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.reStowCostBudgetedTotal = reStowCostBudgetedFeeTotal;
      }
      
      // END
      
      // ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)
      
      if(costType=='itt cost(budgeted)' || all=='all'){
          angular.forEach($scope.estimates.ittCostBudgetedList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  ittCostBudgetedFeeTotal=ittCostBudgetedFeeTotal+parseFloat(0);
             }else{
                 ittCostBudgetedFeeTotal=ittCostBudgetedFeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.ittCostBudgetedTotal = ittCostBudgetedFeeTotal;
      }
      
      // END
      
      if(costType=='agencycrc' || all=='all'){
          angular.forEach($scope.estimates.agencycrcCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  agecnyTotal=agecnyTotal+parseFloat(0);
             }else{
                 agecnyTotal=agecnyTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.agencyCostTotal=agecnyTotal;
      }
      if(costType=='lashing' || all=='all'){
          angular.forEach($scope.estimates.lashCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  lashTotal=lashTotal+parseFloat(0);
             }else{
                 lashTotal=lashTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.lashCostTotal=lashTotal;
      }
      
      if(costType=='Overtime' || all=='all'){
          angular.forEach($scope.estimates.overtimeCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  overtimeTotal=overtimeTotal+parseFloat(0);
             }else{
                 overtimeTotal=overtimeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.overtimeCostTotal=overtimeTotal;
      }
      
//      if(costType=='thc' || all=='all'){
//          angular.forEach($scope.estimates.thccostList, function(value, key){
//              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
//                  thcTotal=thcTotal+parseFloat(0);
//             }else{
//                 thcTotal=thcTotal+parseFloat(value.bcAmount);
//             }
//          });
//          $scope.thcCostTotal=thcTotal;
//      }
//      
      
      if((costType=='slot' || all=='all')  && ($scope.estimates.activity=='JV SLOT PURCHASE ACTIVITY' || $scope.estimates.activity=='SLOT PURCHASE OPERATIONS')){
          angular.forEach($scope.estimates.slotCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  scTotal=scTotal+parseFloat(0);
             }else{
                 scTotal=scTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.slotCostTotal=scTotal;
      }
      if(costType=='insurance' || all=='all'){
          angular.forEach($scope.estimates.insuranceCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  icTotal=icTotal+parseFloat(0);
             }else{
                 icTotal=icTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.insuranceCostTotal=icTotal;
      }
      
      if(costType=='other' || all=='all'){
          
          angular.forEach($scope.estimates.otherCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  ocTotal=ocTotal+parseFloat(0);
             }else{
                 ocTotal=ocTotal+parseFloat(value.bcAmount);
             }
              
          });
          $scope.otherCostTotal=ocTotal;
      }
      
      if(costType=='thc' || all=='all'){
          
          angular.forEach($scope.estimates.thcCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  thcTotal=thcTotal+parseFloat(0);
             }else{
                 thcTotal=thcTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.thcCostTotal=thcTotal;
      }
      
if(costType=='IPA STEVEDORING' || all=='all'){
          
          angular.forEach($scope.estimates.ipastevedoringCostList, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  ipTotal=ipTotal+parseFloat(0);
             }else{
                 ipTotal=ipTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.ipCostTotal=ipTotal;
      }
     // $scope.estimatesTotal=($scope.agentCostTotal+$scope.slotCostTotal+$scope.thcCostTotal+$scope.otherCostTotal+$scope.audiCalCost+$scope.termCostTotal+$scope.tallyCostTotal +$scope.agencyCostTotal).toFixed(2);
      
      $scope.estimatesTotal=(
              (isNaN($scope.agentCostTotal) ? 0 : $scope.agentCostTotal)+
              (isNaN($scope.slotCostTotal) ? 0 : $scope.slotCostTotal)+
              (isNaN($scope.thcCostTotal) ? 0 : $scope.thcCostTotal)+
              (isNaN($scope.ipCostTotal) ? 0 : $scope.ipCostTotal)+
              (isNaN($scope.audiCalCost) ? 0 : $scope.audiCalCost)+
              (isNaN($scope.reeferAllowanceCost) ? 0 : $scope.reeferAllowanceCost)+
              (isNaN($scope.tallyCostTotal) ? 0 : $scope.tallyCostTotal)+
              (isNaN($scope.agencyCostTotal) ? 0 : $scope.agencyCostTotal)+
              (isNaN($scope.lashCostTotal) ? 0 : $scope.lashCostTotal)+
              (isNaN($scope.otherCostTotal) ? 0 : $scope.otherCostTotal)+
              (isNaN($scope.overtimeCostTotal) ? 0 : $scope.overtimeCostTotal)+
              (isNaN($scope.termCostTotal) ? 0 : $scope.termCostTotal)+
              (isNaN($scope.tallyEdiCostTotal) ? 0 : $scope.tallyEdiCostTotal)+
              (isNaN($scope.ittChargesCostTotal) ? 0 : $scope.ittChargesCostTotal)+
              (isNaN($scope.lashingUnlashingTotal) ? 0 : $scope.lashingUnlashingTotal)+
              (isNaN($scope.dardanellesTotal) ? 0 : $scope.dardanellesTotal)+
              (isNaN($scope.portChangeChargeTotal) ? 0 : $scope.portChangeChargeTotal)+
              (isNaN($scope.stateAgentEmptyMonitoringTotal) ? 0 : $scope.stateAgentEmptyMonitoringTotal)+
              (isNaN($scope.tsCostPrivateVendorTotal) ? 0 : $scope.tsCostPrivateVendorTotal)+
              (isNaN($scope.freightTaxChargeTotal) ? 0 : $scope.freightTaxChargeTotal) + 
              (isNaN($scope.aqabaCostChargeTotal) ? 0 : $scope.aqabaCostChargeTotal) +
              (isNaN($scope.suezCanalTransitChargesTotal) ? 0 : $scope.suezCanalTransitChargesTotal) + 
              (isNaN($scope.reStowCostBudgetedTotal) ? 0 : $scope.reStowCostBudgetedTotal) + 
              (isNaN($scope.ittCostBudgetedTotal) ? 0 : $scope.ittCostBudgetedTotal)).toFixed(2);
                   
  };
    
    $scope.addRow = function(otherCostList) {
        var len =0;        
        if($scope.estimates.otherCostList==null || $scope.estimates.otherCostList==undefined){
            $scope.estimates.otherCostList=[];
        }else{
            len = $scope.estimates.otherCostList.length;
        }
        var crAcct='',drAcct='';
        /*if($scope.estimates.vesselOwner=='Third Party'){
            crAcct='20050001';
            drAcct='50010002';
        }*/
        
        var table = {
                costType:'Other Cost',
                accountHeadCode : drAcct,
                accountHeadName:'',
                crAccountHeadCode : crAcct,
                crAccountHeadName:'',
                currency : 'USD',
                exchangeRate : 1,
                bcAmount : '',
                tcAmount : '',
                otherRemarks : '',
                journalNo:'',
                port:'',
                pod:'',
                slNo:0,
                drSubAccountCode:'',
                drSubAccountName:'',
                crSubAccountCode:'',
                crSubAccountName:'',
                drIsSubAccountCode:false,
                crIsSubAccountCode:false,
                drSubAccountCodeList:[],
                crSubAccountCodeList:[],
                otheraccountcheckap:false,
                otheraccountcheck:false   
        
                
             };
        table.siNo = len+1;
        $scope.estimates.otherCostList.push(table);
        
    };

    /**
     * LPO Detail Table - remove Row
     */
    $scope.estimates.deletedEstDtl=[];
    var delDtl=[];
    $scope.removeRow = function(otherCostList) {
        $scope.tablerow = [];
        angular.forEach(otherCostList, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
                if(row.slNo>0){
                    delDtl.push(row.slNo);
                }
            }
        });
        $scope.estimates.otherCostList = $scope.tablerow;
        $scope.estimates.deletedEstDtl=delDtl;
        $scope.totalCal('','all');
    };
    
  /*  $scope.estimates.deletedEstDtl=[];
    var delDtl=[];
    $scope.removeRow = function(otherCostList) {
        $scope.tablerow = [];
        angular.forEach(otherCostList, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
               if(row.slNo>0){
                   delDtl.push(row.slNo);
               }
            }
        });
        $scope.estimates.otherCostList = $scope.tablerow;
        $scope.estimates.deletedEstDtl=delDtl;
    };*/
    
    /**
     * Edit Functionality *************************************
     */
   
    var estimateCode = $stateParams.estimateCode;
    $scope.operation=$stateParams.operation;
    $scope.estimates.vesselOwner=$stateParams.vesselOwner;
    var vesselOwner=$stateParams.vesselOwner;
    if (estimateCode == undefined) {
        
        $scope.isEdit = false;
    } else {
       
        var url='app/estimates/edit?estimateCode='+estimateCode;
        if($scope.operation=='approve'  ){
            url='app/estimates/view?estimateCode='+estimateCode;
        }
        
        else if ($scope.operation=='view'){
            
            url='app/estimates/viewNew?estimateCode='+estimateCode;
        }
        
        else{
            
        }
        $http.get(url).success(function(resultBean) {
            console.log("Edit or view resultBean:::::::::::::::::::::::::");
            console.log(resultBean.estimates);
                $scope.isEdit = true;
              //  $scope.editVoyage=resultBean.estimates.voyageId;
               // $scope.estimates1=resultBean.estimates;
                $scope.estimates = resultBean.estimates;
                $scope.estimates.vesselOwner=vesselOwner;
                $scope.checkAll($scope.estimates.vesselOperator);
                console.log("Edit data");
                console.log($scope.estimates );
               
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    
    $scope.calledit = function() {
        
      if (estimateCode == undefined) {
            
            $scope.isEdit = false;
        } else {
        
        var url='app/estimates/edit?estimateCode='+estimateCode;
        if($scope.operation=='approve'  ){
            url='app/estimates/view?estimateCode='+estimateCode;
        }
        
        else if ($scope.operation=='view'){
            
            url='app/estimates/viewNew?estimateCode='+estimateCode;
        }
        
        else{
            
        }
        $http.get(url).success(function(resultBean) {
            console.log("Edit or view resultBean:::::::::::::::::::::::::");
            console.log(resultBean.estimates);
                $scope.isEdit = true;
              //  $scope.editVoyage=resultBean.estimates.voyageId;
               // $scope.estimates1=resultBean.estimates;
                $scope.estimates = resultBean.estimates;
                $scope.estimates.vesselOwner=vesselOwner;
                $scope.checkAll($scope.estimates.vesselOperator);
                console.log("Edit data");
                console.log($scope.estimates );
               
        }).error(function(data) {
            console.log("data" + data);
        });
        
        $scope.checkAll($scope.estimates.vesselOperator );
        $scope.totalCal('','all');
        
    }
    
        
    };
    
    $scope.checkAll =function(vesselOperator){
       
        $scope.estimates.slotcostcheck=true; 
        $scope.estimates.agentcostcheck=false;
        $scope.estimates.monitoringcostcheck=false;
//        $scope.estimates.thccostcheck=false;
        $scope.otherAccountCheckAllJv=false;             
        $scope.estimates.thccostcheck=true;
        $scope.estimates.thccostcheckap=true;
        $scope.estimates.thciraqcostcheckap=true;
        $scope.estimates.audicalcostcheck=true;
        $scope.estimates.reeferAllowancecostcheck=true;
        $scope.estimates.termcalcostcheck=true;
        $scope.estimates.ipcostcheck=true;
        $scope.estimates.tallycalcostcheck=true;
        $scope.estimates.tallyedicalcostcheck=true;
        $scope.estimates.ittchargescalcostcheck=true;
        $scope.estimates.lashingunlashingcalcostcheck=true;
        $scope.estimates.dardanellescalcostcheck=true;
        $scope.estimates.portchangechargecalcostcheck=true;
        $scope.estimates.stateagentemptymonitoringcalcostcheck=true;
        $scope.estimates.tsCostPrivateVendorcalcostcheck=true;
        $scope.estimates.freightTaxListChargecheck=true;
        $scope.estimates.aqabaPortListChargecheck=true;
        $scope.estimates.suezcanaltransitchargescalcostcheck=true;
        $scope.estimates.restowcostbudgetedcalcostcheck=true;
        $scope.estimates.ittcostbudgetedcalcostcheck=true;
        $scope.estimates.agenycostcheck=true;
        $scope.estimates.lascalcostcheck=true;
        $scope.estimates.overtimecalcostcheck=true;

        
        
        angular.forEach($scope.estimates.otherCostList, function(otherCost){         
            otherCost.otheraccountcheck=false;
        });
        
        if(vesselOperator=='MARSALINER'){ 
             $scope.estimates.slotcostcheckap=true; 
             $scope.estimates.agentcostcheckap=true;
             $scope.estimates.monitoringcostcheckap=true;
             $scope.estimates.thccostcheckap=true; 
             $scope.estimates.thciraqcostcheckap=true;
             $scope.estimates.audicalcostcheckap=true;
             $scope.estimates.reeferAllowancecostcheckap=true;
             $scope.estimates.termcalcostcheckap=true;
             $scope.estimates.tallycalcostcheckap=true;
             $scope.estimates.tallyedicalcostcheckap=true;
             $scope.estimates.ittchargescalcostcheckap=true;
             $scope.estimates.lashingunlashingcalcostcheckap=true;
             $scope.estimates.dardanellescalcostcheckap=true;
             $scope.estimates.portchangechargecalcostcheckap=true;
             $scope.estimates.stateagentemptymonitoringcalcostcheckap=true;
             $scope.estimates.tsCostPrivateVendorcalcostcheckap=true;
             $scope.estimates.freightTaxListChargecheckap = true;
			 $scope.estimates.aqabaPortListChargecheckap = true;
             $scope.estimates.suezcanaltransitchargescalcostcheckap=true;
             $scope.estimates.restowcostbudgetedcalcostcheckap=true;
             $scope.estimates.ittcostbudgetedcalcostcheckap=true;
             $scope.estimates.agenycostcheckap=true;


             $scope.otherAccountCheckAllAp=true; 
             $scope.thcCheckAllAp=true;
             $scope.thciraqCheckAllAp=true;
             angular.forEach($scope.estimates.otherCostList, function(otherCost){
                 otherCost.otheraccountcheckap=true;
                
             });
            }else{
                $scope.estimates.slotcostcheckap=true; 
                $scope.estimates.agentcostcheckap=true;
                $scope.estimates.monitoringcostcheckap=true;
                $scope.estimates.thccostcheckap=true;
                $scope.estimates.thciraqcostcheckap=true;
                $scope.estimates.audicalcostcheckap=true;
                $scope.estimates.reeferAllowancecostcheckap=true;
                $scope.estimates.termcalcostcheckap=true;
                $scope.estimates.tallycalcostcheckap=true;
                $scope.estimates.tallyedicalcostcheckap=true;
                $scope.estimates.ittchargescalcostcheckap=true;
                $scope.estimates.lashingunlashingcalcostcheckap=true;
                $scope.estimates.dardanellescalcostcheckap=true;
                $scope.estimates.portchangechargecalcostcheckap=true;
                $scope.estimates.stateagentemptymonitoringcalcostcheckap=true;
                $scope.estimates.tsCostPrivateVendorcalcostcheckap=true;
                $scope.estimates.freightTaxListChargecheckap = true;
			  	$scope.estimates.aqabaPortListChargecheckap = true;
                $scope.estimates.suezcanaltransitchargescalcostcheckap=true;
                $scope.estimates.restowcostbudgetedcalcostcheckap=true;
                $scope.estimates.ittcostbudgetedcalcostcheckap=true;
                $scope.estimates.agencycalcostcheckap=true;
                $scope.estimates.lascalcostcheckap=true;
                $scope.estimates.overtimecalcostcheckap=true;



            }
        
        angular.forEach($scope.estimates.slotCostList, function(slotcostobj){         
            slotcostobj.otheraccountcheckap=$scope.estimates.slotcostcheckap;
        });
        
        angular.forEach($scope.estimates.agencyCostList, function(agencycostobj){         
            agencycostobj.otheraccountcheckap=$scope.estimates.agentcostcheckap;
        });
        angular.forEach($scope.estimates.monitoringCostList, function (agencyMon){
            agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap 
        });
        angular.forEach($scope.estimates.termCostList, function(termcostobj){         
            termcostobj.otheraccountcheckap=$scope.estimates.termcalcostcheckap;
        });
        angular.forEach($scope.estimates.tallyCostList, function(tallycostobj){         
            tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
        });
        
        angular.forEach($scope.estimates.tallyEdiCostList, function(tallyedicostobj){         
            tallyedicostobj.otheraccountcheckap=$scope.estimates.tallyedicalcostcheckap;
        });
        
        angular.forEach($scope.estimates.ittChargesCostList, function(ittcostobj){         
            ittcostobj.otheraccountcheckap=$scope.estimates.ittchargescalcostcheckap;
        });
        
        angular.forEach($scope.estimates.lashingUnlashingList, function(lashingUnlashingobj){         
            lashingUnlashingobj.otheraccountcheckap=$scope.estimates.lashingunlashingcalcostcheckap;
        });
        
        angular.forEach($scope.estimates.dardanellesList, function(dardanellesobj){         
            dardanellesobj.otheraccountcheckap=$scope.estimates.dardanellescalcostcheckap;
        });
        
        angular.forEach($scope.estimates.portChangeChargeList, function(portChangeChargeobj){         
            portChangeChargeobj.otheraccountcheckap=$scope.estimates.portchangechargecalcostcheckap;
        });
        
        angular.forEach($scope.estimates.stateAgentEmptyMonitoringList, function(stateAgentEmptyMonitoringobj){         
        	stateAgentEmptyMonitoringobj.otheraccountcheckap=$scope.estimates.stateagentemptymonitoringcalcostcheckap;
        });
        
        //ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
        angular.forEach($scope.estimates.tsCostPrivateVendorList, function(tsCostPrivateVendorobj){  
        	tsCostPrivateVendorobj.otheraccountcheckap=$scope.estimates.tsCostPrivateVendorcalcostcheckap;
        });
        //END T/S COST FOR PRIVATE VENDOR
        
          // ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.freightTaxListChargeList, function(portChangeChargeobj){         
            portChangeChargeobj.otheraccountcheckap=$scope.estimates.freightTaxListChargecheckap;
        });
        // END
        
        // ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.aqabaPortListChargeList, function(portChangeChargeobj){         
            portChangeChargeobj.otheraccountcheckap=$scope.estimates.aqabaPortListChargecheckap;
        });
        
        angular.forEach($scope.estimates.suezCanalTransitChargesList, function(suezCanalTransitChargesObj){         
            suezCanalTransitChargesObj.otheraccountcheckap=$scope.estimates.suezcanaltransitchargescalcostcheckap;
        });
        
        angular.forEach($scope.estimates.reStowCostBudgetedList, function(reStowCostBudgetedObj){         
            reStowCostBudgetedObj.otheraccountcheckap=$scope.estimates.restowcostbudgetedcalcostcheckap;
        });
        
        angular.forEach($scope.estimates.ittCostBudgetedList, function(ittCostBudgetedObj){         
            ittCostBudgetedObj.otheraccountcheckap=$scope.estimates.ittcostbudgetedcalcostcheckap;
        });
        
        angular.forEach($scope.estimates.agencycrcCostList, function(agencycrcostobj){         
            agencycrcostobj.otheraccountcheckap=$scope.estimates.agencycalcostcheckap;
        });
        
        angular.forEach($scope.estimates.lashCostList, function(lashcostobj){         
            lashcostobj.otheraccountcheckap=$scope.estimates.lascalcostcheckap;
        });
        
        angular.forEach($scope.estimates.overtimeCostList, function(overtimecostobj){         
            overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
        });
        
        angular.forEach($scope.estimates.thcCostList, function (thcCostObj) {
            thcCostObj.otheraccountcheckap= $scope.estimates.thccostcheckap;
        });
        
        angular.forEach($scope.estimates.ipastevedoringCostList, function (ipCostObj) {
            ipCostObj.otheraccountcheckap= $scope.estimates.thciraqcostcheckap;
        });
    }
    
    $scope.viewJv = function(jvNo) {
        if(invoiceNo != '-'){
        $scope.invoiceNo=jvNo;
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/invoice/freightManifestInvoiceView',
            controller : $controller('fmInvoiceViewController', {
                invoiceNo : invoiceNo,
                $stateParams :$stateParams,
                $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                logger:logger, utilsService:utilsService, $state:$state, $window:$window
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
        } 
    }
    
    $scope.agencyCostApCheckAll =function(){
        
        if ($scope.estimates.agentcostcheckap) {
            $scope.estimates.agentcostcheckap = true;
        } else {
            $scope.estimates.agentcostcheckap = false;
        }
        angular.forEach($scope.estimates.agencyCostList, function (agencycostobj) {
            agencycostobj.otheraccountcheckap=$scope.estimates.agentcostcheckap;
        });
    }
    
    $scope.monitoringCostApCheckAll =function(){
        if ($scope.estimates.monitoringcostcheckap) {
            $scope.estimates.monitoringcostcheckap = true;
        } else {
            $scope.estimates.monitoringcostcheckap = false;
        }
        angular.forEach($scope.estimates.monitoringCostList, function (agencyMon) {
            agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap;
        });
    }

    //TERMS
    
    
    $scope.termCostApCheckAll =function(){
        
        if ($scope.estimates.termcalcostcheckap) {
            $scope.estimates.termcalcostcheckap = true;
        } else {
            $scope.estimates.termcalcostcheckap = false;
        }
        angular.forEach($scope.estimates.termCostList, function (termcostobj) {
            termcostobj.otheraccountcheckap=$scope.estimates.termcalcostcheckap;
        });
    }
    
    
    
    //TALLY
    
    
    $scope.tallyCostApCheckAll =function(){
        
        if ($scope.estimates.tallycalcostcheckap) {
            $scope.estimates.tallycalcostcheckap = true;
        } else {
            $scope.estimates.tallycalcostcheckap = false;
        }
        angular.forEach($scope.estimates.tallyCostList, function (tallycostobj) {
            tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
        });
    }
    
    //TALLY EDI

    $scope.tallyEdiCostApCheckAll = function() {

        if ($scope.estimates.tallyedicalcostcheckap) {
            $scope.estimates.tallyedicalcostcheckap = true;
        } else {
            $scope.estimates.tallyedicalcostcheckap = false;
        }
        angular.forEach($scope.estimates.tallyEdiCostList, function(tallyedicostobj) {
            tallyedicostobj.otheraccountcheckap = $scope.estimates.tallyedicalcostcheckap;
        });
    }
    
    // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT) 
    
    $scope.ittChargesCostApCheckAll = function() {

        if ($scope.estimates.ittchargescalcostcheckap) {
            $scope.estimates.ittchargescalcostcheckap = true;
        } else {
            $scope.estimates.ittchargescalcostcheckap = false;
        }
        angular.forEach($scope.estimates.ittChargesCostList, function(ittcostobj) {
            ittcostobj.otheraccountcheckap = $scope.estimates.ittchargescalcostcheckap;
        });
    }
    
    // END
    
    // ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

    $scope.lashingUnlashingApCheckAll =function(){
       if ($scope.estimates.lashingunlashingcalcostcheckap) {
         $scope.estimates.lashingunlashingcalcostcheckap = true;
       } else {
         $scope.estimates.lashingunlashingcalcostcheckap = false;
       }
       angular.forEach($scope.estimates.lashingUnlashingList, function (lashingUnlashingobj) {
           lashingUnlashingobj.otheraccountcheckap = $scope.estimates.lashingunlashingcalcostcheckap;
       });
    }

    // END
    
   // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

    $scope.dardanellesApCheckAll =function(){
       if ($scope.estimates.dardanellescalcostcheckap) {
         $scope.estimates.dardanellescalcostcheckap = true;
       } else {
         $scope.estimates.dardanellescalcostcheckap = false;
       }
       angular.forEach($scope.estimates.dardanellesList, function (dardanellesobj) {
           dardanellesobj.otheraccountcheckap = $scope.estimates.dardanellescalcostcheckap;
       });
    }

    // END
    
    // ADDED BY SUNDAR FOR PORT CHANGE CHARGES (Port tariff - THLCH _ PCC)

    $scope.portChangeChargeApCheckAll =function(){
       if ($scope.estimates.portchangechargecalcostcheckap) {
         $scope.estimates.portchangechargecalcostcheckap = true;
       } else {
         $scope.estimates.portchangechargecalcostcheckap = false;
       }
       angular.forEach($scope.estimates.portChangeChargeList, function (portchangechargeobj) {
           portchangechargeobj.otheraccountcheckap = $scope.estimates.portchangechargecalcostcheckap;
       });
    }

    // END
    
    // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)

    $scope.stateAgentEmptyMonitoringApCheckAll =function(){
       if ($scope.estimates.stateagentemptymonitoringcalcostcheckap) {
         $scope.estimates.stateagentemptymonitoringcalcostcheckap = true;
       } else {
         $scope.estimates.stateagentemptymonitoringcalcostcheckap = false;
       }
       angular.forEach($scope.estimates.stateAgentEmptyMonitoringList, function (stateAgentEmptyMonitoringobj) {
    	   stateAgentEmptyMonitoringobj.otheraccountcheckap = $scope.estimates.stateagentemptymonitoringcalcostcheckap;
       });
    }

    // END
    
    //ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

   $scope.tsCostPrivateVendorApCheckAll =function(){
      if ($scope.estimates.tsCostPrivateVendorcalcostcheckap) {
        $scope.estimates.tsCostPrivateVendorcalcostcheckap = true;
      } else {
        $scope.estimates.tsCostPrivateVendorcalcostcheckap = false;
      }
      angular.forEach($scope.estimates.tsCostPrivateVendorList, function (tsCostPrivateVendorobj) {
		if(!tsCostPrivateVendorobj.journalNo) {
   	   		tsCostPrivateVendorobj.otheraccountcheckap = $scope.estimates.tsCostPrivateVendorcalcostcheckap;
	   }
      });
   }

   //END T/S COST FOR PRIVATE VENDOR
    
    // ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve_Charges)

   $scope.freightTaxChargeApCheckAll =function(){
      if ($scope.estimates.freightTaxListChargecheckap) {
        $scope.estimates.freightTaxListChargecheckap = true;
      } else {
        $scope.estimates.freightTaxListChargecheckap = false;
      }
      angular.forEach($scope.estimates.freightTaxListChargeList, function (portchangechargeobj) {
          portchangechargeobj.otheraccountcheckap = $scope.estimates.freightTaxListChargecheckap;
      });
   }

   // END
   
   
   // ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)

   $scope.AQABACostChargeApCheckAll =function(){
      if ($scope.estimates.aqabaPortListChargecheckap) {
        $scope.estimates.aqabaPortListChargecheckap = true;
      } else {
        $scope.estimates.aqabaPortListChargecheckap = false;
      }
      angular.forEach($scope.estimates.aqabaPortListChargeList, function (portchangechargeobj) {
          portchangechargeobj.otheraccountcheckap = $scope.estimates.aqabaPortListChargecheckap;
      });
   }

   // END
    
    // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

    $scope.suezCanalTransitChargesApCheckAll =function(){
       if ($scope.estimates.suezcanaltransitchargescalcostcheckap) {
         $scope.estimates.suezcanaltransitchargescalcostcheckap = true;
       } else {
         $scope.estimates.suezcanaltransitchargescalcostcheckap = false;
       }
       angular.forEach($scope.estimates.suezCanalTransitChargesList, function (suezcanaltransitchargescostobj) {
           suezcanaltransitchargescostobj.otheraccountcheckap = $scope.estimates.suezcanaltransitchargescalcostcheckap;
       });
    }

    // END
    
    // ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)

    $scope.reStowCostUnbudgetedApCheckAll =function(){
       if ($scope.estimates.restowcostbudgetedcalcostcheckap) {
         $scope.estimates.restowcostbudgetedcalcostcheckap = true;
       } else {
         $scope.estimates.restowcostbudgetedcalcostcheckap = false;
       }
       angular.forEach($scope.estimates.reStowCostBudgetedList, function (reStowCostBudgetedObj) {
           reStowCostBudgetedObj.otheraccountcheckap = $scope.estimates.restowcostbudgetedcalcostcheckap;
       });
    }

    // END
    
    // ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)

    $scope.ittCostUnbudgetedApCheckAll =function(){
       if ($scope.estimates.ittcostbudgetedcalcostcheckap) {
         $scope.estimates.ittcostbudgetedcalcostcheckap = true;
       } else {
         $scope.estimates.ittcostbudgetedcalcostcheckap = false;
       }
       angular.forEach($scope.estimates.ittCostBudgetedList, function (ittCostBudgetedObj) {
           ittCostBudgetedObj.otheraccountcheckap = $scope.estimates.ittcostbudgetedcalcostcheckap;
       });
    }

    // END
    
    
    //AGENCY CCRC
    

    $scope.agencycrcCostApCheckAll =function(){
        
        if ($scope.estimates.agencycostcheckap) {
            $scope.estimates.agencycostcheckap = true;
        } else {
            $scope.estimates.agencycostcheckap = false;
        }
        angular.forEach($scope.estimates.agencycrcCostList, function (agencycrccostobj) {
            agencycrccostobj.otheraccountcheckap=$scope.estimates.agencycostcheckap;
        });
    }
    
  //Lashing
    $scope.lashingCostApCheckAll =function(){
            
            if ($scope.estimates.lascalcostcheckap) {
                $scope.estimates.lascalcostcheckap = true;
            } else {
                $scope.estimates.lashcalcostcheckap = false;
            }
            angular.forEach($scope.estimates.lashCostList, function (lashcostobj) {
                lashcostobj.otheraccountcheckap=$scope.estimates.lascalcostcheckap;
            });
        }
    
    $scope.overtimeCostApCheckAll =function(){
        
        if ($scope.estimates.overtimecalcostcheckap) {
            $scope.estimates.overtimecalcostcheckap = true;
        } else {
            $scope.estimates.overtimecalcostcheckap = false;
        }
        angular.forEach($scope.estimates.overtimeCostList, function (overtimecostobj) {
            overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
        });
    }
    
    
    
    
    //IP
    $scope.thciraqCheckAll =function(){
        if ($scope.estimates.thciraqcostcheckap) {
            $scope.thciraqCheckAllAp = true;
        } else {
            $scope.thciraqCheckAllAp = false;
        }
        angular.forEach($scope.estimates.ipastevedoringCostList, function (ipastevedoringCost) {
            ipastevedoringCost.ipastevedoring= $scope.estimates.thciraqcostcheckap;
        });
    }
 //THC   
    
$scope.thcCostApCheckAll =function(){
    if ($scope.estimates.thccostcheckap) {
        $scope.thcCheckAllAp = true;
    } else {
        $scope.thcCheckAllAp = false;
    }
    angular.forEach($scope.estimates.thcCostList, function (thcCost) {
        thcCost.otheraccountcheckap= $scope.estimates.thccostcheckap;
    });
}

$scope.thciraqCheckAll =function(){
    if ($scope.estimates.thciraqcostcheckap) {
        $scope.thciraqCheckAllAp = true;
    } else {
        $scope.thciraqCheckAllAp = false;
    }
    angular.forEach($scope.estimates.ipastevedoringCostList, function (ipastevedoringCost) {
        ipastevedoringCost.otheraccountcheckap= $scope.estimates.thciraqcostcheckap;
    });
}

$scope.slotCostApCheckAll =function(){
        
        if ($scope.estimates.slotcostcheckap) {
            $scope.estimates.slotcostcheckap = true;
        } else {
            $scope.estimates.slotcostcheckap = false;
        }
        angular.forEach($scope.estimates.slotCostList, function (slotcostobj) {
            slotcostobj.otheraccountcheckap=$scope.estimates.slotcostcheckap;
        });
    }
    
    $scope.otherCostApCheckAll =function(){
     
        if ($scope.otherAccountCheckAllAp) {
            $scope.otherAccountCheckAllAp = true;
        } else {
            $scope.otherAccountCheckAllAp = false;
        }
        angular.forEach($scope.estimates.otherCostList, function (otherCost) {
            otherCost.otheraccountcheckap= $scope.otherAccountCheckAllAp;
        });
    }
    
    $scope.otherCostJvCheckAll =function(){
        debugger;
        if ($scope.otherAccountCheckAllJv) {
            $scope.otherAccountCheckAllJv = true;
        } else {
            $scope.otherAccountCheckAllJv = false;
        }
        angular.forEach($scope.estimates.otherCostList, function (otherCost) {
            otherCost.otheraccountcheck= $scope.otherAccountCheckAllJv;
        });
    }
    
    
    $scope.toggleBlock = function(blockId) {
        $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    
    
    

    $scope.getSlotCostDtl=function(slotCostObj){
        $scope.estimates.portCode=slotCostObj.port;
        $scope.estimates.pod=slotCostObj.pod;
        if(slotCostObj.bcAmount>0){
            $http.post('app/estimates/getSlotCostDtl',$scope.estimates).success(function(data) {
                
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        template : 'slotCostDtl',
                        scope : $scope
                    });
            });
        }else{
            logger.logError("Slot cost not found!.");
        }
        
    }
    
    //suresh area starts
        $scope.getonloadslotdtl = function(){
            
            if($scope.estimates.slotCostList.length > 0){
                
                angular.forEach($scope.estimates.slotCostList, function(value,key){
                    $scope.estimates.portCode=$scope.estimates.slotCostList[key].port;
                    $scope.estimates.pod=$scope.estimates.slotCostList[key].pod;
                    if($scope.estimates.slotCostList[key].bcAmount>0){
                        $http.post('app/estimates/getSlotCostDtl',$scope.estimates).success(function(data) {  
                            if(data.slotCostDtlList.length > 0){
                                $scope.estimates.slotCostList[key].statusApprove = "true";
                            }else{
                                $scope.estimates.slotCostList[key].statusApprove = "false";   
                            }
                                                
                    });
                    }else {
                        $scope.estimates.slotCostList[key].statusApprove = "false"; 
                    }
                    
                    
                });
                
            }
           
        }
      //suresh area Ends 
    
    
    $scope.slotcostExcel=function(slotCostObj){
        $scope.estimates.portCode=slotCostObj.port;
        $scope.estimates.pod=slotCostObj.pod;
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="SlotCost"+slotCostObj.port+"-"+slotCostObj.pod+"-"+n+""+s+""+ms+".xlsx";   
        $scope.estimates.filename="SlotCost"+slotCostObj.port+"-"+slotCostObj.pod+"-"+n+""+s+""+ms;
        if(slotCostObj.bcAmount>0){
            
            $http.post('app/estimates/slotcostExcel',$scope.estimates).success(function(datas) {
                $('#exportXl').remove();
                   $('.btn-info').append('<div id="exportXl"></div>');
                 var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'                        
                          $('#exportXl').append(file);
                          $("#tbExcelExport").bind('click', function() {
                          });
                          $('#tbExcelExport').simulateClick('click'); 
               });      
            
            
         /*   $http.post('app/estimates/getSlotCostDtl',$scope.estimates).success(function(data) {
                $scope.obj={
                        slotCostDtlList:'',
                        slotCostDtl:'',
                        filename:''
                }
                $scope.obj.slotCostDtlList = data.slotCostDtlList; 
                $scope.obj.slotCostDtl=data.slotCostDtl;
                $scope.obj.filename="SlotCost"+slotCostObj.port+"-"+slotCostObj.pod+"-"+n+""+s+""+ms;
                    
            });*/
        }else{
            logger.logError("Unable to download excel.");
        }
        
    }
    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];        
    }
    
    $scope.files = [];
    $scope.estimates.files = [];    
    $scope.adduploadfiles = function() {
        debugger
        var obj = []
    
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.estimates.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + "same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.estimates.files.push($scope.excelfile.name);

        }

    }
    
    $scope.adduploadfiles1 = function() {
        debugger
        var obj = []
    
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.estimates.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + "same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            
            $scope.estimates.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                agentCorrectionId : ''
            });
      //      $scope.agentCorrection.files.push($scope.excelfile.name);

        }

    }
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete1 = [];
        $scope.add1 = [];
        
        $scope.tempfiles = $scope.estimates.files;
        
         
         for(var i=0;i<$scope.tempfiles.length;i++){
             if(filename == $scope.tempfiles[i]){
                            
                 $scope.delete1.push($scope.tempfiles[i]);
                 $scope.delete1 = [];
                
             }else{
                         
                 $scope.add1.push($scope.tempfiles[i]);              
                
                 
             }
             $scope.estimates.files = $scope.delete1;
             $scope.estimates.files = $scope.add1;
            
             
         }     

    }

    $scope.downloadNewFile = function(id) {
        debugger;
        $("#" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#" + id).simulateClick('click');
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
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

   
    $scope.closeDialog = function() {
        
       
        ngDialog.close();
        
    };
    
     /* print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
   
    
});  

app.controller('tableCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('estimates.otherCostList[trIndex].accountHeadCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
          //  $scope.estimates.otherCostList[$scope.$index].isCurrencyBlocked=false;
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode =true;
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue=='10120001' || newValue=='10040004'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010002'){
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else{
                $scope.estimates.otherCostList[$scope.$index].drSubAccountCodeList=[];
                $scope.estimates.otherCostList[$scope.$index].drIsSubAccountCode=false;
            }
        
        }
    });
    
    
    
    $scope.$watch('estimates.otherCostList[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
                $scope.estimates.otherCostList[$scope.$index].exchangeRate=data;
            }).error(function(data) {
            });
            
        }
    });
    
    $scope.$watch('estimates.otherCostList[trIndex].crAccountHeadCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
          //  $scope.estimates.otherCostList[$scope.$index].isCurrencyBlocked=false;
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode =true;
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue=='10120001' || newValue=='10040004'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010002'){
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList = datas;
                    $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode=true;
                    }).error(function(datas) {
                });   
            }else{
                $scope.estimates.otherCostList[$scope.$index].crSubAccountCodeList=[];
                $scope.estimates.otherCostList[$scope.$index].crIsSubAccountCode=false;
            }
      
        }
    });
});


app.controller('estimatesDateCtrlTp', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
 
	$scope.confirm = function() {
		$scope.estimates.jvDate = $('#approvedDt').val();
		if ($scope.estimates.jvDate == '' || $scope.estimates.jvDate == null) {
			logger.logError("Please select date.");
		} else {

			/*   $scope.estimates.thcCostList[0].voyageId=$scope.estimates.voyageId;
   
			   $http.post('app/thcatuqr/checking', $scope.estimates.thcCostList).success(function(resultBean) {
				  if (resultBean.message) {
				  logger.logError(resultBean.message);
				  }else {
					  $scope.estimates.slotCostList[0].voyageId=$scope.estimates.voyageId;
   
					  $scope.result = $scope.estimates.slotCostList.filter(function (a) {
											  
											  var key = a.port;
											  if (!this[key]) {
												  this[key] = true;
												  return true;
											  }
										  }, Object.create(null));
					  $http.post('app/thcatuqr/checking1',$scope.result).success(function(result) {
						if (result.message1) {
						   logger.logError(result.message1);
						 }
						else{*/

			var res = $scope.estimates.jvDate.split("/");
			$http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.estimates.jvDate).success(function(datas) {
				if (datas) {
					logger.logError("Account closed for year " + res[2]);
					$scope.estimates.jvDate = '';
					$('#approvedDt').val('')
				} else {


					let today = new Date();
					let fiveDaysAgo = new Date(today);
					fiveDaysAgo.setDate(today.getDate() - 0);

					const formatDate = (date) => {
						let day = String(date.getDate()).padStart(2, '0');
						let month = String(date.getMonth() + 1).padStart(2, '0');
						let year = date.getFullYear();
						return `${day}/${month}/${year}`;
					};

					let todayFormatted = formatDate(today);
					let fiveDaysAgoFormatted = formatDate(fiveDaysAgo);

					function stringToDate(_date, _format, _delimiter) {
						var formatLowerCase = _format.toLowerCase();
						var formatItems = formatLowerCase.split(_delimiter);
						var dateItems = _date.split(_delimiter);
						var monthIndex = formatItems.indexOf("mm");
						var dayIndex = formatItems.indexOf("dd");
						var yearIndex = formatItems.indexOf("yyyy");
						var month = parseInt(dateItems[monthIndex]);
						month -= 1;
						var formatedDate = new Date(dateItems[yearIndex], month, dateItems[dayIndex]);
						return formatedDate;
					}

					stringToDate("17/9/2014", "dd/MM/yyyy", "/");
					stringToDate("9/17/2014", "mm/dd/yyyy", "/")
					stringToDate("9-17-2014", "mm-dd-yyyy", "-")

					var date1 = stringToDate($scope.estimates.jvDate, "dd/MM/yyyy", "/");
					var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");

					var resd = $scope.estimates.jvDate;
					var res = $scope.estimates.jvDate.split("/");
					var year = (new Date).getFullYear();

					if (date1 > date2) {
						//logger.logError("System will not allow backdated entry.");
						logger.logError("System will not allow future date entry.");
						$scope.estimates.jvDate = "";
					} else if (res[2] > year) {
						logger.logError("System will not allow to post future year of entry" + '\n' + resd + ". Please select current year's date.");
						$scope.estimates.jvDate = "";
					} else {

						ngDialog.close();

						if ($scope.estimates.method == "saveapprove") {
							$scope.saveEstimatesThirdParty($scope.estimates.operation);
						}
						if ($scope.estimates.method == "approve") {
							$scope.approveThirdPartyEstimates();
						}
						if ($scope.estimates.method == 'jvpost') {
							$scope.jvcostAccountPosting();
						}
					}
				}
			})
			// }
			/*}).error(function(data) {
			});
		}
	 }).error(function(data) {
		 logger.logError("Unable to Save");
	 });*/

		}
	}
    $scope.closePopup = function(){
        ngDialog.close();
    }
});

app.directive('formatNumber', function($filter) {
    return {
        require: 'ngModel',
        link: function(scope, element, attrs, ngModelCtrl) {
            function formatViewValue(value) {
                return value ? $filter('number')(parseFloat(value), 2) : ''; // Ensure it's a valid float
            }

            // Convert formatted value back to number when updating model
            ngModelCtrl.$parsers.push(function(value) {
                return value ? parseFloat(value.replace(/,/g, '')) : null; // Convert back to clean number
            });

            // Format the value when loading data
            ngModelCtrl.$formatters.push(function(value) {
                return formatViewValue(value);
            });

            // Format on blur
            element.bind('blur', function() {
                var formattedValue = formatViewValue(ngModelCtrl.$modelValue);
                element.val(formattedValue);
            });

            // Remove formatting when user focuses on input
            element.bind('focus', function() {
                element.val(ngModelCtrl.$modelValue);
            });
        }
    };
});