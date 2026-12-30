
'use strict';
app.controller('estimatesAddCtrl', function($scope, $rootScope, $http, $location, logger,$stateParams,$filter,$controller,ngDialog) {
    $scope.companyNameEstimates = '';
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.currencyList = [];
    $scope.companyList = [];
    $scope.portList=[];
    
    /*$scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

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
            expectedRvDays : 0,
            actualRvDays : 0,
            currencyCode : 'USD',
            exchangeRate:1,
            companyCode : '',
            entryDate : '',
            currencyName:'',
            companyName:'',
            charterHireCost : 0,
			reeferAllowanceCost: 0,
            miscCalCost : 0,
            miscCalCostRemarks :'',
            audiCalCost : 0,
            audiCalCostRemarks :'',
            termCost: 0,
            termCostRemarks:'',
            tallyCost: 0,
            tallyCostRemarks:'',
            lashCost: 0,
            overtimeCost: 0,
            lashCostRemarks:'',
            overtimeCostRemarks:'',
            agencymCost: 0,
            agencyCostRemarks:'',
            charterRemarks : '',  
			reeferAllowanceRemarks: '',          
            fuelOilCost:0,
            fuelRemarks:'',            
            gasOilCost : 0,
            gastOilRemarks : '',  
            
            vlsfoCost: 0,
            lsmgoCost: 0,
            vlsfoRemarks: '',
            lsmgoRemarks: '',
            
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
            miscCostListNew:[],
            lashCostList:[],
            overtimeCostList:[],
            insuranceCostList:[],
            deletedEstDtl:[],
            thcCostList:[],
            ipastevedoringCostList :[],
            chartercostcheckap:false,
			reeferAllowancecostcheckap: false,
            misccalcostcheckap:false,
            misccalcostcheck : false,
            audicalcostcheckap:false,
            audicalcostcheck : false,
            insuranceCheckAllAp:false,
            termcalcostcheckap:false,
            termcalcostcheck : false,
            tallycalcostcheckap:false,
            tallyedicalcostcheckap:false,
            ittchargescalcostcheckap:false,
            lashingunlashingcalcostcheckap:false,
            dardanellescalcostcheckap:false,
            portchangechargecalcostcheckap:false,
            freightTaxListChargecheckap:false,
            aqabaPortListChargecheckap:false,
            suezcanaltransitchargescalcostcheckap:false,
            restowcostbudgetedcalcostcheckap:false,
            ittcostbudgetedcalcostcheckap:false,
            stateagentemptymonitoringcalcostcheckap:false,
            tsCostPrivateVendorcalcostcheckap:false,
            lascalcostcheckap:false,
            lascalcostcheck:false,
            overtimecalcostcheckap:false,
            overtimecalcostcheck:false,
            tallycalcostcheck : false,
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
            tsCostPrivateVendorcalcostcheck : false,
            lascalcostcheck:false,
            overtimecalcostcheck:false,
            agencycalcostcheckap:false,
            agencycalcostcheck : false,
            chartercostcheck:false,       
			reeferAllowancecostcheck: false, 
            bunkercostcheckap:false,
            fuelOilCostcheckap:false,
            gasOilCostcheckap:false,
            
            vlsfoCostcheckap:false,
            lsmgoCostcheckap:false,
            
            thccostcheckap:false,
            thciraqcostcheckap:false,
            bunkercostcheck:false,      
            portcostcheckap:false,
            portcostcheck:false,  
            ipcostcheck:false,
            thccostcheck:false,  
            agentcostcheckap:false,
            agentcostcheck:false,
            monitoringcostcheckap:false,
            monitoringcostcheck:false,
            misccostcheckap:false,
            misccostcheck:false,
            operation:'',
            voyCommenceDt:'',
            voyCompletionDt:'',
            jvDate:'',
            approvedDt:'',
            files:[],
            portWiseVlsfoList:[],
            portWiseLsmgoList:[],
            portWiseVlsfoCheckAp:false,
            portWiseLsmgoCheckAp:false,
            portWiseCharterHireCost: [],
            portWiseCharterHireCheckAp: false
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

    
    var date = day + "/" + month + "/" + year;
    $scope.estimates.entryDate=date;
   // alert($stateParams.vesselCode);
    //alert($stateParams.voyageId);
    $scope.estimates.vesselCode=$stateParams.vesselCode;
    $scope.estimates.vesselName=$stateParams.vesselName;
    $scope.estimates.voyageId=$stateParams.voyageId;
    $scope.estimates.vesselOwner=$stateParams.vesselOwner;
    $scope.voyageCostingStatus=$stateParams.voyageCostingStatus;
    $scope.voyageClose = $stateParams.voyageClose;
    $scope.isdisabled=false;
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
        if($scope.companydetails.text == 'C0001'){
            $scope.isdisabled=true;
        }
    }).error(function(datas) {
    });
    
    
    $scope.getDropDownValues = function(){
        $http.get('app/invoice/lpo/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            if($scope.estimates.vesselOwner=='Third Party'){
                $scope.addRow($scope.estimates.otherCostList)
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
                $http.post('app/dashboard/getUserObj').success(function(comdatas){
                  //  $scope.estimates.companyCode=comdatas.companyCode;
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
   
    var frmData = new FormData();
    var filepaths;
    var dataFiles;


    $scope.saveEstimates = function(opr){
        console.log("Estimate save data");
        $scope.estimates.entryDate = $('#entryDate').val();
        
        /* --- UNWANTED VALIDATION COMMENTED OUT START --- */
        /*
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
        */
        /* --- UNWANTED VALIDATION COMMENTED OUT END --- */
       
        console.log($scope.estimates);
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
            $('#approvebutton').attr('disabled', false);
        }else  if($scope.estimates.entryDate==''){
            logger.logError("Please select entry date");
            $('#approvebutton').attr('disabled', false);
        }
        /* --- UNWANTED VALIDATION ERROR CALL COMMENTED OUT START --- */
        /*
        else if(otherCostValid){
            $('#approvebutton').attr('disabled', false);
            logger.logError(errorMsg);
        }
        */
        /* --- UNWANTED VALIDATION ERROR CALL COMMENTED OUT END --- */
        else{        
        if($scope.isEdit==false){
            $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
                if(resultBean.success){
            $http.post('app/estimates/save',$scope.estimates).success(function(resultBean) {
                $('#approvebutton').attr('disabled', false);
                if (resultBean.success) {
                    logger.logSuccess(resultBean.message);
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
                   
                    $location.path("/controlscreen/estimateList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Save");
            });
            
                }else {
                logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
            }
          
            }).error(function(data) {
                logger.logError("Unable to Approve");
            });
        }else{
            $http.post('app/estimates/update',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess(resultBean.message);
                    if(resultBean.code!=null){
                    if(resultBean.code!='' && opr=='Approve'){
                        
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    }
                    
                    if($scope.estimates.files != null && $scope.estimates.files.length != undefined && $scope.estimates.files.length != null && $scope.estimates.files.length > 0){
                        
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
                    }
                    
                    $location.path("/controlscreen/estimateList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Update");
            });
        }
        }
        
    };
    
 
    $scope.openDatePopup = function(opr,method){
      	 
      	 // --- NEW LOGIC ADDED HERE ---
      	 if (opr === 'Approve') {
      	     // 1. Validate that at least one checkbox is checked
      	     if (!$scope.isAnyCostChecked()) {
      	         logger.logError("Please select at least one cost to approve.");
      	         return;
      	     }
      	     
      	     // 2. Validate Port Wise Bunker if Voyage is not closed
      	     if ($scope.voyageClose !== 'Y') {
          		 if (!$scope.isOnlyPortWiseBunker_and_charterhireSelected()) {
          			 logger.logError("Voyage is not closed. Only the Port Wise Bunker Cost  / Port Wise Charter Hire Cost can be approved. Please deselect all other costs.");
          			 return; 
          		 }
      	     }
      	 }
      	 
           $scope.estimates.operation=opr;
           $('#approvebutton').attr('disabled', true);
               if(method=='approve' || method=='jvpost' || method=='saveapprove'){
               $scope.estimates.method=method;
                      ngDialog.open({
                  scope : $scope,
                  template : 'estimateacctposting',
                  controller : $controller('estimatesDateCtrl', {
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
                    $scope.saveEstimates(opr);
           }
       }
   
    $scope.approveEstimates = function(){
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
            $('#approvebutton').attr('disabled', false);
        }else if($scope.estimates.entryDate==''){
            logger.logError("Entry date is empty unable to approve!");
            $('#approvebutton').attr('disabled', false);
        }   else if(otherCostValid){
            logger.logError(errorMsg);
            $('#approvebutton').attr('disabled', false);
        }else{ 
            $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
            if(resultBean.success){
                $http.post('app/estimates/approve',$scope.estimates).success(function(resultBean) {
                    $('#approvebutton').attr('disabled', false);
                    if (resultBean.success) { 
                     
                        logger.logSuccess(resultBean.message);
                       
                        if(resultBean.code!=''){
                            $location.path("/controlscreen/estimateList");
                            var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                            var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                            wnd.print();   
                        }
                      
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
    $scope.approveThirdPartyEstimates = function(){
        console.log("Estimate Approve data");
        $scope.estimates.entryDate = $('#entryDate').val();
        console.log($scope.estimates); 
        if($scope.estimates.companyCode==''){
            logger.logError("Please select company");
        }else if($scope.estimates.entryDate==''){
            logger.logError("Entry date is empty unable to approve!");
        }else{   
            $http.post('app/estimates/approveThirdParty',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Approved Successfully.");
                    if(resultBean.code!=''){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Approve");
            });
        }
    };
    $scope.saveEstimatesThirdParty = function(){
        console.log("Estimate save data");
        $scope.estimates.entryDate = $('#entryDate').val();
        console.log($scope.estimates);
        if($scope.estimates.entryDate==''){
            logger.logError("Please select entry date");
        }else{        
        if($scope.isEdit==false){
            $http.post('app/estimates/saveThirdParty',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Saved Successfully.");
                    if(resultBean.code!=''){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateList");
                } else {
                    logger.logError(resultBean.message);
                }
            }).error(function(data) {
                logger.logError("Unable to Save");
            });
        }else{
            $http.post('app/estimates/updateThirdParty',$scope.estimates).success(function(resultBean) {
                if (resultBean.success) {
                    logger.logSuccess("Estimates Updated Successfully.");
                    if(resultBean.code!=''){
                        var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }
                    $location.path("/controlscreen/estimateList");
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
    
    $scope.getVoyage = function(){
        $http.post('app/estimates/voyage',$scope.estimates.vesselCode).success(function(resultBean) {
            if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {
                $scope.voyageList = resultBean.voyageList;
            }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
    };
    
    $scope.$watch('estimates.voyageId', function(newValue, oldValue) {
        $scope.estimates.sectorName = ''
        $scope.estimates.sectorCode = ''
        $scope.portList=[];
       
        if(newValue != ''){
            
           // $scope.voyageHeaderdetails($stateParams.voyageParam);
            
           if($scope.operation=='view'){
               
               $scope.getVoyageDetailsView(); 
               $scope.getPort();
           
           }else{
               
              
               $scope.getVoyageDetails();
               $scope.getPort();
           }
         
           
        }
    });
    
    
    //get header details
    
    $scope.voyageHeaderdetails = function(voyage){
        if(($scope.estimates.voyageId!=null && $scope.estimates.voyageId!='') ||
                (voyage!=null && voyage!='') ){
            
            var voyage1="";
            if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
             
                voyage1=$scope.estimates.voyageId;
                
            }else if(voyage!=null && voyage!=''){
                
                voyage1=voyage;
            }
          
         $http.post('app/estimates/voyageHeaderdetails',voyage1).success(function(resultBean) {
             console.log("estimate dtl");
             console.log(resultBean.estimates);
             if (resultBean.success == false) {
                 logger.logError(resultBean.message);
             } else { console.log("after set calling header");
             
             $scope.estimates.vesselName=$stateParams.vesselParam;
             $scope.estimates.voyageId=voyage1;
             $scope.estimates.sectorName = resultBean.estimates.sectorName;
             $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
             $scope.estimates.activity = resultBean.estimates.activity;
             $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
             $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
             $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
             $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
             if($scope.estimates.chApprovedDt != "" && $scope.estimates.chApprovedDt != null ){
                 $scope.estimates.charterHireCost =  $scope.estimates.charterHireCost ;
                 $scope.estimates.charterHireCostApproved =  $scope.estimates.charterHireCostApproved ;
            }else{
            $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
            $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
            }
			if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
			     $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
			     $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
			}else{
				$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
				$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
			}
             
             if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                 $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                 $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
            }else{
            $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
            $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
            $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

            }

             if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                 $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                 $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
            }else{
            $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
            $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
            $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
            $scope.estimates.portSequence= resultBean.estimates.portSequence;
            $scope.estimates.port= resultBean.estimates.port;

            }
        
             $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
             $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
             $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
              $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
              
             }
         }).error(function(data) {
             logger.logError("Please try again later.");
         });
       }
     
     };
    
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
        
        console.log("Call refresh");
        
       var msg=false;
       var url = 'app/portTariffDetails/refreshCosting?voyage=' + $scope.estimates.voyageId +'&vessel=' + $scope.estimates.vesselCode ;
        //var url = 'app/portTariffDetails/refresh?voyage=' + $scope.estimates.voyageId +'&vessel=' + $scope.estimates.vesselCode ;
        $http.get(url).success(function(datas) {
         
            var url ='app/estimates/refresh?voyage='+$scope.estimates.voyageId;
            $http.get(url).success(function(datass) {
              var url = 'voyageCosting/exportExcel?voyage=' + $scope.estimates.voyageId +'&revenueParam=FALSE' ;
                $http.get(url).success(function(data) {
                  
                    if (data.success == true) {
                        $scope.calledit();
                       $scope.getVoyageDetails1();
                       logger.logSuccess("Refreshed successfully!");
                    }else{
                        $scope.calledit();
                        $scope.getVoyageDetails1();
                        logger.logSuccess("Refreshed successfully!");
                    }
                  }).error(function(data) {
                      $scope.calledit();
                   $scope.getVoyageDetails1();
                   logger.logError("Error Please Try Again 1");
                });
                
            }).error(function(datass) {
                msg=true;
                $scope.calledit();
                $scope.getVoyageDetails1();
                logger.logError("Please try again later.2");
            });
           
        }).error(function(data) {
            msg=true;
            logger.logError("Please try again later.3");
        }); 
        
        
    }
    
    $scope.getVoyageDetails = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
//            if(!$scope.isEdit){    
//                $scope.refreshCosting();
//            }else{
//                $scope.refreshCosting();
//                $scope.getVoyageDetails1();
//            }
            $scope.getVoyageDetails1();
        }
        
        }
    
    
    $scope.getVoyageDetailsView = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
//            if(!$scope.isEdit){    
//                $scope.refreshCosting();
//            }else{
//                $scope.refreshCosting();
//                $scope.getVoyageDetails1();
//            }
            $scope.getVoyageDetails1View();
        }
        
        }
    
    
    
    $scope.getVoyageDetails1View = function(){
       if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
         
    	   var estimateCode = $stateParams.estimateCode;
    	   
        $http.post('app/estimates/voyagedetailsView?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit + '&estimateCode=' + estimateCode).success(function(resultBean) {
            console.log("estimate dtl");
            console.log(resultBean.estimates);
            if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {
                console.log("after set calling watch");
                $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;
                $scope.estimates.portWiseCharterHireCost = resultBean.portWiseCharterHireCost;
                
                $scope.estimates.sectorName = resultBean.estimates.sectorName;
                $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                $scope.estimates.activity = resultBean.estimates.activity;
                $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                if($scope.estimates.chApprovedDt != "" && $scope.estimates.chApprovedDt != null ){
                    $scope.estimates.charterHireCost =  $scope.estimates.charterHireCost ;
                    $scope.estimates.charterHireCostApproved =  $scope.estimates.charterHireCostApproved ;
               }else{
               $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
               $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
               }

                $scope.estimates.jvNoVLSFO = resultBean.estimates.jvNoVLSFO;
                $scope.estimates.bukVLSFOApprovedDt = resultBean.estimates.bukVLSFOApprovedDt;

                $scope.estimates.jvNoLSMGO = resultBean.estimates.jvNoLSMGO;
                $scope.estimates.bukLSMGOApprovedDt = resultBean.estimates.bukLSMGOApprovedDt;
			   
			    if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
			        $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
			        $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
			   }else{
				   $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
				   $scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
			   }
                
                
                if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                    $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                    $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
               }else{
               $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
               $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
               $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

               }
                
                

                if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                    $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                    $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
               }else{
               $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
               $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
               $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
               $scope.estimates.portSequence= resultBean.estimates.portSequence;
               $scope.estimates.port= resultBean.estimates.port;

               }
                
                /*
                if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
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

               }
                */
               
                //$scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                
                //12-01-2017
               // $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
               // $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                
                
                $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
               
                 $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                
                
                //05-04-2017
                $scope.insusample = resultBean.insuranceCostList;
                
                console.log($scope.insusample);
                
                $scope.insuranceCostList = [];
                //$scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                
                debugger;
                angular.forEach(resultBean.insuranceCostList, function(insuranceCostList){
                    var isAdd = true;
                    angular.forEach($scope.estimates.insuranceCostList, function(insuranceCost){
                        if(insuranceCost.costType == insuranceCostList.costType && insuranceCost.journalNo!=null && insuranceCost.journalNo!=""){
                            isAdd = false;
                            $scope.insuranceCostList.push(insuranceCost);
                        }                        
                    });
                    if(isAdd){
                        $scope.insuranceCostList.push(insuranceCostList);
                    }                    
                    console.log($scope.estimates.insuranceCostList);
                });
                $scope.estimates.insuranceCostList=$scope.insuranceCostList;
                
                if(!$scope.isEdit){
                    $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                    $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
					$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
                    $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                    $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                    $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;
                    
                    $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                    $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                    $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                    
                    
                   /* $scope.estimates.termCost = resultBean.estimates.termCost;
                    $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                    

                    $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                    $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                    

                    $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                    $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                    
                    $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
                    $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                    $scope.estimates.fuelOilCostApproved= resultBean.estimates.fuelOilCostApproved;
                    $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                    $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                    $scope.estimates.gasOilCostApproved= resultBean.estimates.gasOilCostApproved;
                    $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                    
                    $scope.estimates.vlsfoCost= resultBean.estimates.vlsfoCost;
                    $scope.estimates.vlsfoCostApproved= resultBean.estimates.vlsfoCostApproved;
                    $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                    $scope.estimates.lsmgoCost= resultBean.estimates.lsmgoCost;
                    $scope.estimates.lsmgoCostApproved= resultBean.estimates.lsmgoCostApproved;
                    $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                    
                    
                    $scope.estimates.portCost= resultBean.estimates.portCost;
                    $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                    $scope.estimates.portCostList=resultBean.portCostList;
                    $scope.estimates.agencyCostList=resultBean.agencyCostList;
                    $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                    $scope.estimates.miscCostListNew=resultBean.miscCostListNew;
                    $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                    $scope.estimates.thcCostList=resultBean.thcCostList;
                    $scope.estimates.ipastevedoringCostList=resultBean.ipastevedoringCostList;
                    $scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                    $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;                    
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
                    $scope.estimates.lashCostList=resultBean.lashCostList;
					$scope.estimates.overtimeCostList = resultBean.overtimeCostList;

					$scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					$scope.estimates.aqabaPortListChargeList = resultBean.aqabaPortListChargeList;

                    $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                    $scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                    $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                    $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;

                   
                    console.log("Port cost");
                    console.log(resultBean);
                }else{
                    
                }
                $scope.checkAll($scope.estimates.vesselOperator );
                $scope.totalCal('','all');
            }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
      }
    
    };
    
    
     /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }

    
    $scope.getVoyageDetails1 = function(){
       if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
         
	   var estimateCode = $stateParams.estimateCode;
         
        $http.post('app/estimates/voyagedetailsNew1?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit + '&estimateCode=' + estimateCode).success(function(resultBean) {
            console.log("estimate dtl");
            console.log(resultBean.estimates);
            if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {
                console.log("after set calling watch");

                $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;
                $scope.estimates.portWiseCharterHireCost = resultBean.portWiseCharterHireCost;
                $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                
                $scope.estimates.sectorName = resultBean.estimates.sectorName;
                $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                $scope.estimates.activity = resultBean.estimates.activity;
                $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                if(resultBean.estimates.chApprovedDt != "" && resultBean.estimates.chApprovedDt != null ){
	               $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
	               $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
	                $scope.estimates.chApprovedDt= resultBean.estimates.chApprovedDt;
	                $scope.estimates.jvNoCH= resultBean.estimates.jvNoCH;
	                
               }else{
                   $scope.estimates.charterHireCost =  resultBean.estimates.charterHireCost;
                   $scope.estimates.charterHireCostApproved =  resultBean.estimates.charterHireCostApproved;
               }
                
//              lsmgo & vlsfo
                $scope.estimates.jvNoVLSFO = resultBean.estimates.jvNoVLSFO;
                $scope.estimates.bukVLSFOApprovedDt = resultBean.estimates.bukVLSFOApprovedDt;

                $scope.estimates.jvNoLSMGO = resultBean.estimates.jvNoLSMGO;
                $scope.estimates.bukLSMGOApprovedDt = resultBean.estimates.bukLSMGOApprovedDt;

			   if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
			        $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
			        $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
			   }else{
			   	$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
			   	$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
			   }
                
                if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                    $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                    $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
               }else{
               $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
               $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
               $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

               }
                
                

                if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                    $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                    $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
               }else{
               $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
               $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
               $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
               $scope.estimates.portSequence= resultBean.estimates.portSequence;
               $scope.estimates.port= resultBean.estimates.port;

               }
                
                /*
                if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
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

               }
                */
               
                //$scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                
                //12-01-2017
               // $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
               // $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                
                
                $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                 $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                
                //05-04-2017
                $scope.insusample = resultBean.insuranceCostList;
                
                console.log($scope.insusample);
                
                $scope.insuranceCostList = [];
                //$scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                
                debugger;
                angular.forEach(resultBean.insuranceCostList, function(insuranceCostList){
                    var isAdd = true;
                    angular.forEach($scope.estimates.insuranceCostList, function(insuranceCost){
                        if(insuranceCost.costType == insuranceCostList.costType && insuranceCost.journalNo!=null && insuranceCost.journalNo!=""){
                            isAdd = false;
                            $scope.insuranceCostList.push(insuranceCost);
                        }                        
                    });
                    if(isAdd){
                        $scope.insuranceCostList.push(insuranceCostList);
                    }                    
                    console.log($scope.estimates.insuranceCostList);
                });
                $scope.estimates.insuranceCostList=$scope.insuranceCostList;

                $scope.estimates.totalBunkerCost= resultBean.estimates.totalBunkerCost;
                
//                if(!$scope.isEdit){
                    $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                    $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
					$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
                    $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                    $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                    $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;
                    
                    $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                    $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                    $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                    
                    
                   /* $scope.estimates.termCost = resultBean.estimates.termCost;
                    $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                    

                    $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                    $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                    

                    $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                    $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                    
                    $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                    $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
                    $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                    $scope.estimates.fuelOilCostApproved= resultBean.estimates.fuelOilCostApproved;
                    $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                    $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                    $scope.estimates.gasOilCostApproved= resultBean.estimates.gasOilCostApproved;
                    $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                    
                    $scope.estimates.vlsfoCost= resultBean.estimates.vlsfoCost;
                    $scope.estimates.vlsfoCostApproved= resultBean.estimates.vlsfoCostApproved;
                    $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                    $scope.estimates.lsmgoCost= resultBean.estimates.lsmgoCost;
                    $scope.estimates.lsmgoCostApproved= resultBean.estimates.lsmgoCostApproved;
                    $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                    
                    $scope.estimates.portCost= resultBean.estimates.portCost;
                    $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                    $scope.estimates.portCostList=resultBean.portCostList;
                    $scope.estimates.agencyCostList=resultBean.agencyCostList;
                    $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                    $scope.estimates.miscCostListNew=resultBean.miscCostListNew;
                    $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                    $scope.estimates.thcCostList=resultBean.thcCostList;
                    $scope.estimates.ipastevedoringCostList=resultBean.ipastevedoringCostList;
                    $scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                    $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;                    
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
                    $scope.estimates.lashCostList=resultBean.lashCostList;
                    $scope.estimates.overtimeCostList=resultBean.overtimeCostList;

					$scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					$scope.estimates.aqabaPortListChargeList = resultBean.aqabaportListChargeList;

                    $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                     $scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                     $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                     $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;

                   
                    console.log("Port cost");
                    console.log(resultBean);
//                }else{
//                    
//                }
                $scope.checkAll($scope.estimates.vesselOperator );
                $scope.totalCal('','all');
            }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
      }
    
    };
    
 
    $scope.cancel = function() {
        $location.path("/controlscreen/estimateList");
  };
  
  $scope.checkEmpty=function(obj){
     
      if(obj=='' || obj==null || isNaN(obj) || obj==undefined){
          alert(obj);
          $scope.obj=0;
      }
  }
  
  $scope.totalCal = function(costType,all) {
      
      $scope.charterHireCost=0;$scope.reeferAllowanceCost = 0;$scope.bunkerCostTotal=0;$scope.miscCalCost=0; $scope.termCostTotal=0; $scope.tallyCostTotal=0;$scope.tallyEdiCostTotal=0;$scope.ittChargesCostTotal=0;$scope.lashingUnlashingTotal=0;$scope.dardanellesTotal=0;$scope.portChangeChargeTotal=0;$scope.stateAgentEmptyMonitoringTotal=0;$scope.freightTaxChargeTotal=0;$scope.aqabaCostChargeTotal=0;$scope.suezCanalTransitChargesTotal=0;$scope.reStowCostBudgetedTotal=0;$scope.ittCostBudgetedTotal=0;$scope.lashCostTotal=0;$scope.overtimeCostTotal=0; $scope.agencyCostTotal=0,$scope.tsCostPrivateVendorTotal=0;
      //$scope.audiCalCost=0;
      $scope.portCostTotal=0;$scope.agentCostTotal=0;$scope.monitoringCostTotal=0;$scope.miscCostTotal=0;$scope.insuranceCostTotal=0;$scope.otherCostTotal=0;$scope.thcCostTotal=0;$scope.ipCostTotal=0;
      $scope.portWiseVlsfoTotal=0; $scope.portWiseLsmgoTotal=0; $scope.portWiseCharterHireTotal=0;
      var pcTotal=0,acTotal=0,mfeeTotal=0,mpcfeeTotal=0,icTotal=0,ocTotal=0,bunkerCostTot=0,chcTotal=0,thcTotal=0,tecTotal=0,tallTotal=0,tallEdiTotal=0,ittChargeTotal=0,lashUnlashTotal=0,dardanellesChargeTotal=0,portChangeChargeFeeTotal=0,stateAgentEmptyMonitoringFeeTotal=0,freightTaxChargeFeeTotal=0,aqabaCostChargeFeeTotal=0,suezCanalTransitChargesFeeTotal=0,suezCanalTransitChargesFeeTotal=0,reStowCostBudgetedFeeTotal=0,ittCostBudgetedFeeTotal=0,lashTotal=0,overtimeTotal=0,agecnyTotal=0,ipTotal=0,tsCostPrivateVendorFeeTotal=0;
      var portWiseVlsfoFeeTotal=0, portWiseLsmgoFeeTotal=0, portWiseCharterHireFeeTotal=0;
      
      var sumPorts = function(list, key) {
    	    var t = 0;
    	    angular.forEach(list, function(row) {
    	        var v = parseFloat(row[key]);
    	        if (!isNaN(v)) t += v;
    	    });
    	    return Math.round(t * 100) / 100;
    	};
    	var chList = $scope.estimates.portWiseCharterHireCost;
    	var vlList = $scope.estimates.portWiseVlsfoList;
    	var lsList = $scope.estimates.portWiseLsmgoList;
    	if (chList && chList.length > 0) { $scope.estimates.charterHireCost = sumPorts(chList, 'ch_cost'); }
    	if (vlList && vlList.length > 0) { $scope.estimates.vlsfoCost = sumPorts(vlList, 'bunker_cost'); }
    	if (lsList && lsList.length > 0) { $scope.estimates.lsmgoCost = sumPorts(lsList, 'bunker_cost'); }

      
      if(costType=='charter' || all=='all'){    	 
          $scope.charterHireCost=parseFloat(($scope.estimates.charterHireCost=='')?0:$scope.estimates.charterHireCost) ;
      }
	  if(costType=='reeferAllowance' || all=='all'){
	      $scope.reeferAllowanceCost=parseFloat(($scope.estimates.reeferAllowanceCost=='')?0:$scope.estimates.reeferAllowanceCost) ;
	  }
      if(costType=='misc' || all=='all'){
          $scope.miscCalCost=parseFloat(($scope.estimates.miscCalCost=='')?0:$scope.estimates.miscCalCost)+
          parseFloat(($scope.estimates.audiCalCost=='')?0:$scope.estimates.audiCalCost);
          
      }
    /*  
      if(costType=='audit' || all=='all'){
          $scope.audiCalCost=parseFloat(($scope.estimates.audiCalCost=='')?0:$scope.estimates.audiCalCost) ;
      }*/
      if(costType=='bunker' || all=='all'){
          //alert(isNaN($scope.estimates.gasOilCost));
          $scope.bunkerCostTotal=parseFloat((($scope.estimates.gasOilCost=='')?0:$scope.estimates.gasOilCost) )+parseFloat(($scope.estimates.fuelOilCost=='')?0:$scope.estimates.fuelOilCost)
          +parseFloat(($scope.estimates.vlsfoCost=='')?0:$scope.estimates.vlsfoCost)+parseFloat(($scope.estimates.lsmgoCost=='')?0:$scope.estimates.lsmgoCost);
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
      
      if(costType=='Misc Port Cost' || all=='all'){
          angular.forEach($scope.estimates.miscCostListNew, function(value, key){
              if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                  mpcfeeTotal=mpcfeeTotal+parseFloat(0);
             }else{
                 mpcfeeTotal=mpcfeeTotal+parseFloat(value.bcAmount);
             }
          });
          $scope.miscCostTotal=mpcfeeTotal;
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
		
		if(costType=='port wise vlsfo' || all=='all'){
		    angular.forEach($scope.estimates.portWiseVlsfoList, function(value, key){
		        if(value.bunker_cost=='' || value.bunker_cost=='NaN' || value.bunker_cost==undefined){
		            portWiseVlsfoFeeTotal=portWiseVlsfoFeeTotal+parseFloat(0);
		       }else{
		           portWiseVlsfoFeeTotal=portWiseVlsfoFeeTotal+parseFloat(value.bunker_cost);
		       }
		    });
		    $scope.portWiseVlsfoTotal = portWiseVlsfoFeeTotal;
		}
		
		if(costType=='port wise lsmgo' || all=='all'){
		    angular.forEach($scope.estimates.portWiseLsmgoList, function(value, key){
		        if(value.bunker_cost=='' || value.bunker_cost=='NaN' || value.bunker_cost==undefined){
		            portWiseLsmgoFeeTotal=portWiseLsmgoFeeTotal+parseFloat(0);
		       }else{
		           portWiseLsmgoFeeTotal=portWiseLsmgoFeeTotal+parseFloat(value.bunker_cost);
		       }
		    });
		    $scope.portWiseLsmgoTotal = portWiseLsmgoFeeTotal;
		}
		
		if(costType=='port wise charter hire' || all=='all'){
    	    angular.forEach($scope.estimates.portWiseCharterHireCost, function(value, key){
    	        if(value.ch_cost=='' || value.ch_cost=='NaN' || value.ch_cost==undefined){
    	            portWiseCharterHireFeeTotal += parseFloat(0);
    	       }else{
    	           portWiseCharterHireFeeTotal += parseFloat(value.ch_cost);
    	       }
    	    });
    	    $scope.portWiseCharterHireTotal = portWiseCharterHireFeeTotal;
    	}

      
     $scope.estimatesTotal = ((isNaN($scope.charterHireCost) ? 0 : $scope.charterHireCost) + (isNaN($scope.reeferAllowanceCost) ? 0 : $scope.reeferAllowanceCost) + (isNaN($scope.miscCalCost) ? 0 : $scope.miscCalCost) + (isNaN($scope.bunkerCostTotal) ? 0 : $scope.bunkerCostTotal) + (isNaN($scope.portCostTotal) ? 0 : $scope.portCostTotal) + (isNaN($scope.agentCostTotal) ? 0 : $scope.agentCostTotal) + (isNaN($scope.monitoringCostTotal) ? 0 : $scope.monitoringCostTotal) + (isNaN($scope.insuranceCostTotal) ? 0 : $scope.insuranceCostTotal) + (isNaN($scope.thcCostTotal) ? 0 : $scope.thcCostTotal) + (isNaN($scope.ipCostTotal) ? 0 : $scope.ipCostTotal) + (isNaN($scope.termCostTotal) ? 0 : $scope.termCostTotal) + (isNaN($scope.audiCalCost) ? 0 : $scope.audiCalCost) + (isNaN($scope.tallyCostTotal) ? 0 : $scope.tallyCostTotal) + (isNaN($scope.lashCostTotal) ? 0 : $scope.lashCostTotal) + (isNaN($scope.overtimeCostTotal) ? 0 : $scope.overtimeCostTotal) + (isNaN($scope.agencyCostTotal) ? 0 : $scope.agencyCostTotal) + (isNaN($scope.tallyEdiCostTotal) ? 0 : $scope.tallyEdiCostTotal) + (isNaN($scope.ittChargesCostTotal) ? 0 : $scope.ittChargesCostTotal) + (isNaN($scope.lashingUnlashingTotal) ? 0 : $scope.lashingUnlashingTotal) + (isNaN($scope.dardanellesTotal) ? 0 : $scope.dardanellesTotal) + (isNaN($scope.portChangeChargeTotal) ? 0 : $scope.portChangeChargeTotal) + (isNaN($scope.freightTaxChargeTotal) ? 0 : $scope.freightTaxChargeTotal) + (isNaN($scope.aqabaCostChargeTotal) ? 0 : $scope.aqabaCostChargeTotal) + (isNaN($scope.suezCanalTransitChargesTotal) ? 0 : $scope.suezCanalTransitChargesTotal) + (isNaN($scope.reStowCostBudgetedTotal) ? 0 : $scope.reStowCostBudgetedTotal) + (isNaN($scope.ittCostBudgetedTotal) ? 0 : $scope.ittCostBudgetedTotal) + (isNaN($scope.stateAgentEmptyMonitoringTotal) ? 0 : $scope.stateAgentEmptyMonitoringTotal) + (isNaN($scope.tsCostPrivateVendorTotal) ? 0 : $scope.tsCostPrivateVendorTotal)).toFixed(2);
     
    };
    
    $scope.addRow = function(otherCostList) {
        var len =0;
     
        if($scope.estimates.otherCostList==null || $scope.estimates.otherCostList==undefined){
            $scope.estimates.otherCostList=[];
        }else{
            len = $scope.estimates.otherCostList.length;
        }
        var crAcct='',drAcct='';
      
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
                slNo:0,
                port:'',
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
        if($scope.operation=='approve'){
            url='app/estimates/view?estimateCode='+estimateCode;
        }
        else if ($scope.operation=='view'){
            
            url='app/estimates/viewNew?estimateCode='+estimateCode; 
            
        }
        $http.get(url).success(function(resultBean) {
            console.log("resultBean view or edit :::::::::::::::::::::::::");
            console.log(resultBean.estimates);
                $scope.isEdit = true;
              //  $scope.editVoyage=resultBean.estimates.voyageId;
               // $scope.estimates1=resultBean.estimates;
                $scope.estimates = resultBean.estimates;
                
                $scope.estimates.vesselOwner=vesselOwner;
            
                $scope.checkAll($scope.estimates.vesselOperator);
                $scope.totalCal('','all');
                console.log($scope.estimates);
                
                if (resultBean.estimates.files != null) {
                    angular.forEach(resultBean.estimates.files, function(value, index) {
                       
                       var dummy = value.filename;
                       
                       $scope.files.push({
                           filename :  value.filename,
                           filepath : value.filepath,
                           agentCorrectionId : ''
                       });

                       
                   });
                  
}
             
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    
    // call edit
    
    $scope.calledit = function() {
        
        if (estimateCode == undefined) {
            
            $scope.isEdit = false;
        } else {
    
    var url='app/estimates/edit?estimateCode='+estimateCode;
    if($scope.operation=='approve'){
        url='app/estimates/view?estimateCode='+estimateCode;
    }
    else if ($scope.operation=='view'){
        
        url='app/estimates/viewNew?estimateCode='+estimateCode; 
        
    }
    $http.get(url).success(function(resultBean) {
        console.log("resultBean view or edit :::::::::::::::::::::::::");
        console.log(resultBean.estimates);
            $scope.isEdit = true;
          //  $scope.editVoyage=resultBean.estimates.voyageId;
           // $scope.estimates1=resultBean.estimates;
            $scope.estimates = resultBean.estimates;
            
            $scope.estimates.vesselOwner=vesselOwner;
        
            $scope.checkAll($scope.estimates.vesselOperator);
            $scope.totalCal('','all');
            console.log($scope.estimates);
            
            if (resultBean.estimates.files != null) {
                angular.forEach(resultBean.estimates.files, function(value, index) {
                   
                   var dummy = value.filename;
                   
                   $scope.files.push({
                       filename :  value.filename,
                       filepath : value.filepath,
                       agentCorrectionId : ''
                   });

                   
               });
              
}
         
    }).error(function(data) {
        console.log("data" + data);
    });
    
    $scope.checkAll($scope.estimates.vesselOperator );
    $scope.totalCal('','all');
    
    }
    
    };
    
    // end call
    
    
    $scope.checkAll =function(vesselOperator){
        $scope.estimates.chartercostcheck=true;
        $scope.estimates.reeferAllowancecostcheck=true;
        $scope.estimates.misccalcostcheck=true;
        $scope.estimates.audicalcostcheck=true;
        $scope.estimates.termcalcostcheck=true;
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
        $scope.estimates.lascalcostcheck=true;
        $scope.estimates.overtimecalcostcheck=true;

        $scope.estimates.agencycalcostcheck=true;
        $scope.estimates.bunkercostcheck=true;
        $scope.estimates.portcostcheck=true; 
        $scope.estimates.ipcostcheck=true;
        $scope.estimates.thccostcheck=true;
        $scope.estimates.thccostcheckap=true;
        $scope.estimates.thciraqcostcheckap=true;
        $scope.estimates.agentcostcheck=false;
        $scope.estimates.monitoringcostcheck=false;
        $scope.estimates.misccostcheck=true;
        $scope.insuranceCheckAllJv=true;
        $scope.otherAccountCheckAllJv=false;              
        angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
			if(!insuranceCost.journalNo) {          
            	insuranceCost.otheraccountcheck= true;
			}
        });
        
        angular.forEach($scope.estimates.otherCostList, function(otherCost){   
			if(!otherCost.journalNo) {      
            	otherCost.otheraccountcheck=false;
			}
        });
        
        if(vesselOperator=='MARSALINER'){
          
        	if ($scope.estimates.portWiseCharterHireCost && $scope.estimates.portWiseCharterHireCost.length > 0) {
        	    $scope.estimates.chartercostcheckap = false; 
        	    $scope.estimates.chartercostcheck = false;
        	} else if ($scope.estimates.jvNoCH != null && $scope.estimates.jvNoCH != '') {
        	    $scope.estimates.chartercostcheckap = false; // Uncheck if fully approved
        	} else {
        	    $scope.estimates.chartercostcheckap = true;  // Check default if unapproved
        	}
             
             $scope.estimates.reeferAllowancecostcheckap=true;
             $scope.estimates.bunkercostcheckap=false;
             $scope.estimates.portcostcheckap=true; 
             $scope.estimates.ipcostcheck=true;
             $scope.estimates.agentcostcheckap=true;
             $scope.estimates.monitoringcostcheckap=true;
             $scope.estimates.misccostcheckap=true;
             $scope.estimates.misccalcostcheckap=true;
             $scope.estimates.termcalcostcheckap=true;
             $scope.estimates.tallycalcostcheckap=true;
             $scope.estimates.tallyedicalcostcheckap=true;
             $scope.estimates.ittchargescalcostcheckap=true;
             $scope.estimates.lashingunlashingcalcostcheckap=true;
             $scope.estimates.dardanellescalcostcheckap=true;
			 $scope.estimates.portchangechargecalcostcheckap = true;
             $scope.estimates.stateagentemptymonitoringcalcostcheckap=true;
             $scope.estimates.tsCostPrivateVendorcalcostcheckap=true;
			 $scope.estimates.freightTaxListChargecheckap = true;
			 $scope.estimates.aqabaPortListChargecheckap =true;
             $scope.estimates.suezcanaltransitchargescalcostcheckap=true;
             $scope.estimates.restowcostbudgetedcalcostcheckap=true;
             $scope.estimates.ittcostbudgetedcalcostcheckap=true;
             $scope.estimates.lascalcostcheckap=true;
             $scope.estimates.overtimecalcostcheckap=true;
             $scope.estimates.agencycalcostcheckap=true;

             $scope.estimates.portWiseVlsfoCheckAp=false;
             $scope.estimates.portWiseLsmgoCheckAp=false;
             $scope.estimates.portWiseCharterHireCheckAp = false;
             
             $scope.estimates.insuranceCheckAllAp=true;
             $scope.otherAccountCheckAllAp=true;
             $scope.thcCheckAllAp=true;
             $scope.thciraqCheckAllAp=true;
             
			 if(!$scope.estimates.jvNoFO)
             	$scope.estimates.fuelOilCostcheckap=false;

			 if(!$scope.estimates.jvNoGO)
             	$scope.estimates.gasOilCostcheckap=false;
             
			 if(!$scope.estimates.jvNoVLSFO)
             	$scope.estimates.vlsfoCostcheckap=false;

			 if(!$scope.estimates.jvNoLSMGO)
             	$scope.estimates.lsmgoCostcheckap=false;
             
             angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
				if(!insuranceCost.journalNo) {
                 	insuranceCost.otheraccountcheckap= true;
                }
             });
             
             angular.forEach($scope.estimates.otherCostList, function(otherCost){
				if(!otherCost.journalNo) {
                 	otherCost.otheraccountcheckap=true;
				 }
             });
            }else{
                $scope.estimates.agentcostcheckap=true;
                $scope.estimates.monitoringcostcheckap=true;
                $scope.estimates.misccostcheckap=true;
                $scope.estimates.audicalcostcheckap=true;
                $scope.estimates.misccalcostcheckap=true;
                $scope.estimates.termcalcostcheckap=true;
                $scope.estimates.tallycalcostcheckap=true;
                $scope.estimates.tallyedicalcostcheckap=true;
                $scope.estimates.ittchargescalcostcheckap=true;
                $scope.estimates.lashingunlashingcalcostcheckap=true;
                $scope.estimates.dardanellescalcostcheckap=true;
			    $scope.estimates.portchangechargecalcostcheckap = true;
	             $scope.estimates.stateagentemptymonitoringcalcostcheckap=true;
	             $scope.estimates.tsCostPrivateVendorcalcostcheckap=true;
			    $scope.estimates.freightTaxListChargecheckap = true;
			    $scope.estimates.aqabaPortListChargecheckap = true;
                $scope.estimates.suezcanaltransitchargescalcostcheckap=true;
                $scope.estimates.restowcostbudgetedcalcostcheckap=true;
                $scope.estimates.ittcostbudgetedcalcostcheckap=true;
                $scope.estimates.lascalcostcheckap=true;
                $scope.estimates.overtimecalcostcheckap=true;
                $scope.estimates.agencycalcostcheckap=true;

                $scope.estimates.portWiseVlsfoCheckAp=false;
                $scope.estimates.portWiseLsmgoCheckAp=false;
                
            }
        angular.forEach($scope.estimates.portCostList, function (portCostObj) {
			if(!portCostObj.journalNo) {
				portCostObj.otheraccountcheckap= $scope.estimates.portcostcheckap;
			}
        });
        angular.forEach($scope.estimates.agencyCostList, function (agencyCostObj) {
			if(!agencyCostObj.journalNo) {
            	agencyCostObj.otheraccountcheckap= $scope.estimates.agentcostcheckap;
			}
        });
        angular.forEach($scope.estimates.monitoringCostList, function (agencyMon){
			if(!agencyMon.journalNo) {
            	agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap;
			} 
        });
        angular.forEach($scope.estimates.miscCostListNew, function (miscCost){
			if(!miscCost.journalNo) {
            	miscCost.otheraccountcheckap= $scope.estimates.misccostcheckap;
			}
        });
        angular.forEach($scope.estimates.thcCostList, function (thcCostObj) {
			if(!thcCostObj.journalNo) {
            	thcCostObj.otheraccountcheckap= $scope.estimates.thccostcheckap;
			}
        });
        angular.forEach($scope.estimates.ipastevedoringCostList, function (ipCostObj) {
			if(!ipCostObj.journalNo) {
            	ipCostObj.otheraccountcheckap= $scope.estimates.thciraqcostcheckap;
			}
        });
        
        angular.forEach($scope.estimates.termCostList, function(termcostobj){ 
			if(!termcostobj.journalNo) {        
            	termcostobj.otheraccountcheckap=$scope.estimates.termcalcostcheckap;
			}
        });
        angular.forEach($scope.estimates.tallyCostList, function(tallycostobj){     
			if(!tallycostobj.journalNo) {    
            	tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
			}
        });
        angular.forEach($scope.estimates.tallyEdiCostList, function(tallyedicostobj){  
			if(!tallyedicostobj.journalNo) {       
            	tallyedicostobj.otheraccountcheckap=$scope.estimates.tallyedicalcostcheckap;
			}
        });
        // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT) 
        angular.forEach($scope.estimates.ittChargesCostList, function(ittchargescostobj){     
			if(!ittchargescostobj.journalNo) {    
            	ittchargescostobj.otheraccountcheckap=$scope.estimates.ittchargescalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
        angular.forEach($scope.estimates.lashingUnlashingList, function(lashingUnlashingobj){      
			if(!lashingUnlashingobj.journalNo) {   
            	lashingUnlashingobj.otheraccountcheckap=$scope.estimates.lashingunlashingcalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
        angular.forEach($scope.estimates.dardanellesList, function(dardanellesobj){         
			if(!dardanellesobj.journalNo) {
            	dardanellesobj.otheraccountcheckap=$scope.estimates.dardanellescalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR PORT CHANGE CHARGES (Port tariff - THLCH _ PCC)
        angular.forEach($scope.estimates.portChangeChargeList, function(portChangeChargeobj){  
			if(!portChangeChargeobj.journalNo) {       
            	portChangeChargeobj.otheraccountcheckap=$scope.estimates.portchangechargecalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
        angular.forEach($scope.estimates.stateAgentEmptyMonitoringList, function(stateAgentEmptyMonitoringobj){ 
			if(!stateAgentEmptyMonitoringobj.journalNo) {        
        		stateAgentEmptyMonitoringobj.otheraccountcheckap=$scope.estimates.stateagentemptymonitoringcalcostcheckap;
			}
        });
        // END 
        
         //ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
        angular.forEach($scope.estimates.tsCostPrivateVendorList, function(tsCostPrivateVendorobj){ 
			if(!tsCostPrivateVendorobj.journalNo) {        
        		tsCostPrivateVendorobj.otheraccountcheckap=$scope.estimates.tsCostPrivateVendorcalcostcheckap;
			}
        });
        //END T/S COST FOR PRIVATE VENDOR
               
        // ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.freightTaxListChargeList, function(portChangeChargeobj){ 
			if(!portChangeChargeobj.journalNo) {        
            	portChangeChargeobj.otheraccountcheckap=$scope.estimates.freightTaxListChargecheckap;
			}
        });
        // END
        
        // ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.aqabaPortListChargeList, function(portChangeChargeobj){     
			if(!portChangeChargeobj.journalNo) {    
            	portChangeChargeobj.otheraccountcheckap=$scope.estimates.aqabaPortListChargecheckap;
			}
        });
        // END
        
        // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
        angular.forEach($scope.estimates.suezCanalTransitChargesList, function(suezCanalTransitChargesObj){   
			if(!suezCanalTransitChargesObj.journalNo) {      
            	suezCanalTransitChargesObj.otheraccountcheckap=$scope.estimates.suezcanaltransitchargescalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)
        angular.forEach($scope.estimates.reStowCostBudgetedList, function(reStowCostBudgetedObj){      
			if(!reStowCostBudgetedObj.journalNo) {   
            	reStowCostBudgetedObj.otheraccountcheckap=$scope.estimates.restowcostbudgetedcalcostcheckap;
			}
        });
        // END
        // ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)
        angular.forEach($scope.estimates.ittCostBudgetedList, function(ittCostBudgetedObj){      
			if(!ittCostBudgetedObj.journalNo) {   
            	ittCostBudgetedObj.otheraccountcheckap=$scope.estimates.ittcostbudgetedcalcostcheckap;
			}
        });
        // END
        angular.forEach($scope.estimates.lashCostList, function(lashcostobj){  
			if(!lashcostobj.journalNo) {       
            	lashcostobj.otheraccountcheckap=$scope.estimates.lascalcostcheckap;
			}
        });
        
        angular.forEach($scope.estimates.overtimeCostList, function(overtimecostobj){      
			if(!overtimecostobj.journalNo) {   
           		overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
			}
        });
        
        
        angular.forEach($scope.estimates.agencycrcCostList, function(agencycrcostobj){    
			if(!agencycrcostobj.journalNo) {     
            	agencycrcostobj.otheraccountcheckap=$scope.estimates.agencycalcostcheckap;
			}
        });
        
        angular.forEach($scope.estimates.portWiseVlsfoList, function(obj){    
			if(!obj.journalNo) {     
            	obj.otheraccountcheckap=$scope.estimates.portWiseVlsfoCheckAp;
			}
        });
        angular.forEach($scope.estimates.portWiseLsmgoList, function(obj){    
			if(!obj.journalNo) {     
            	obj.otheraccountcheckap=$scope.estimates.portWiseLsmgoCheckAp;
			}
        });
        angular.forEach($scope.estimates.portWiseCharterHireCost, function(obj){    
            if(!obj.journalNo) {     
                obj.otheraccountcheckap = $scope.estimates.portWiseCharterHireCheckAp;
            }
        });
        
     // Check if Port Wise data exists. If yes, completely disable the main table's approval flag
        if ($scope.estimates.portWiseCharterHireCost && $scope.estimates.portWiseCharterHireCost.length > 0) {
            $scope.estimates.chartercostcheckap = false; 
            $scope.estimates.chartercostcheck = false;
        } else if ($scope.estimates.jvNoCH != null && $scope.estimates.jvNoCH != '') {
            $scope.estimates.chartercostcheckap = false; // Uncheck if fully approved
        } else {
            $scope.estimates.chartercostcheckap = true;  // Check default if unapproved
        }
        
        var allInsuranceApproved = true;
        var hasInsuranceData = ($scope.estimates.insuranceCostList && $scope.estimates.insuranceCostList.length > 0);
        
        if (hasInsuranceData) {
            angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
                if (!insuranceCost.journalNo || insuranceCost.journalNo === '') {
                    allInsuranceApproved = false; // Found unapproved data
                }
            });
        } else {
            allInsuranceApproved = false;
        }
        
        $scope.allInsuranceApprovedFlag = (hasInsuranceData && allInsuranceApproved);

        if ($scope.allInsuranceApprovedFlag) {
            $scope.insuranceCheckAllAp = false;
            $scope.estimates.insuranceCheckAllAp = false;
        } else {
            $scope.insuranceCheckAllAp = true;
            $scope.estimates.insuranceCheckAllAp = true;
        }

        angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
            if (!insuranceCost.journalNo || insuranceCost.journalNo === '') {
                insuranceCost.otheraccountcheckap = $scope.insuranceCheckAllAp;
            } else {
                insuranceCost.otheraccountcheckap = false; // Ensure rows with JVPR No are unchecked
            }
        });
        
    }
    
    $scope.bunkercostcheckapCheckAll =function(){
        if ($scope.estimates.bunkercostcheckap) {
			
            $scope.estimates.bunkercostcheckap = true;
			
			if(!$scope.estimates.jvNoFO)
            	$scope.estimates.fuelOilCostcheckap=true;

			if(!$scope.estimates.jvNoGO)
            	$scope.estimates.gasOilCostcheckap=true;

			if(!$scope.estimates.jvNoVLSFO)
            	$scope.estimates.vlsfoCostcheckap=true;

			if(!$scope.estimates.jvNoLSMGO)
            	$scope.estimates.lsmgoCostcheckap=true;

        } else {
			
            $scope.estimates.bunkercostcheckap = false;
			
			if(!$scope.estimates.jvNoFO)
            	$scope.estimates.fuelOilCostcheckap=false;

			if(!$scope.estimates.jvNoGO)
            	$scope.estimates.gasOilCostcheckap=false;

			if(!$scope.estimates.jvNoVLSFO)
            	$scope.estimates.vlsfoCostcheckap=false;

			if(!$scope.estimates.jvNoLSMGO)
            	$scope.estimates.lsmgoCostcheckap=false;
        }
    }
    
    $scope.otherCostApCheckAll =function(){
        if ($scope.otherAccountCheckAllAp) {
            $scope.otherAccountCheckAllAp = true;
        } else {
            $scope.otherAccountCheckAllAp = false;
        }
        angular.forEach($scope.estimates.otherCostList, function (otherCost) {
			if(!otherCost.journalNo) {
            	otherCost.otheraccountcheckap= $scope.otherAccountCheckAllAp;
			}
        });
    }
    
    $scope.portCostApCheckAll =function(){
        if ($scope.estimates.portcostcheckap) {
            $scope.estimates.portcostcheckap = true;
        } else {
            $scope.estimates.portcostcheckap = false;
        }
        angular.forEach($scope.estimates.portCostList, function (portCostObj) {
			if(!portCostObj.journalNo) {
            	portCostObj.otheraccountcheckap= $scope.estimates.portcostcheckap;
			}
        });
    }
    
    $scope.agencyCostApCheckAll =function(){
        if ($scope.estimates.agentcostcheckap) {
            $scope.estimates.agentcostcheckap = true;
        } else {
            $scope.estimates.agentcostcheckap = false;
        }
        angular.forEach($scope.estimates.agencyCostList, function (agencyCostObj) {
			if(!agencyCostObj.journalNo) {
            	agencyCostObj.otheraccountcheckap= $scope.estimates.agentcostcheckap;
			}
        });
    }
    
    $scope.monitoringCostApCheckAll =function(){
        if ($scope.estimates.monitoringcostcheckap) {
            $scope.estimates.monitoringcostcheckap = true;
        } else {
            $scope.estimates.monitoringcostcheckap = false;
        }
        angular.forEach($scope.estimates.monitoringCostList, function (agencyMon) {
			if(!agencyMon.journalNo) {
            	agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap;
			}
        });
    }
    
    $scope.miscCostApCheckAll =function(){
        if ($scope.estimates.misccostcheckap) {
            $scope.estimates.misccostcheckap = true;
        } else {
            $scope.estimates.misccostcheckap = false;
        }
        angular.forEach($scope.estimates.miscCostListNew, function (miscCost) {
			if(!miscCost.journalNo) {
            	miscCost.otheraccountcheckap= $scope.estimates.misccostcheckap;
			}
        });
    }
    
    $scope.otherCostJvCheckAll =function(){
        if ($scope.otherAccountCheckAllJv) {
            $scope.otherAccountCheckAllJv = true;
        } else {
            $scope.otherAccountCheckAllJv = false;
        }
        angular.forEach($scope.estimates.otherCostList, function (otherCost) {
			if(!otherCost.journalNo) {
            	otherCost.otheraccountcheck= $scope.otherAccountCheckAllJv;
			}
        });
    }
    $scope.insuranceCostApCheckAll =function(){
        if ($scope.insuranceCheckAllAp) {
            $scope.insuranceCheckAllAp = true;
        } else {
            $scope.insuranceCheckAllAp = false;
        }
        angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
			if(!insuranceCost.journalNo) {
            	insuranceCost.otheraccountcheckap= $scope.insuranceCheckAllAp;
			}
        });
    }
    $scope.thcCostApCheckAll =function(){
        if ($scope.estimates.thccostcheckap) {
            $scope.thcCheckAllAp = true;
        } else {
            $scope.thcCheckAllAp = false;
        }
        angular.forEach($scope.estimates.thcCostList, function (thcCost) {
			if(!thcCost.journalNo) {
            	thcCost.otheraccountcheckap= $scope.estimates.thccostcheckap;
			}
        });
    }
    
    $scope.thciraqCheckAll =function(){
        if ($scope.estimates.thciraqcostcheckap) {
            $scope.thciraqCheckAllAp = true;
        } else {
            $scope.thciraqCheckAllAp = false;
        }
        angular.forEach($scope.estimates.ipastevedoringCostList, function (ipastevedoringCost) {
			if(!ipastevedoringCost.journalNo) {
            	ipastevedoringCost.otheraccountcheckap= $scope.estimates.thciraqcostcheckap;
			}
        });
    }
    
    $scope.insuranceCostJvCheckAll =function(){
        if ($scope.estimates.insuranceCheckAllJv) {
            $scope.estimates.insuranceCheckAllJv = true;
        } else {
            $scope.estimates.insuranceCheckAllJv = false;
        }
        angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
			if(!insuranceCost.journalNo) {
            	insuranceCost.otheraccountcheck= $scope.estimates.insuranceCheckAllJv;
			}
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
			if(!termcostobj.journalNo) {
            	termcostobj.otheraccountcheckap=$scope.estimates.termcalcostcheckap;
			}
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
			if(!tallycostobj.journalNo) {
            	tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
			}
        });
    }
    
$scope.tallyEdiCostApCheckAll =function(){
        
        if ($scope.estimates.tallyedicalcostcheckap) {
            $scope.estimates.tallyedicalcostcheckap = true;
        } else {
            $scope.estimates.tallyedicalcostcheckap = false;
        }
        angular.forEach($scope.estimates.tallyEdiCostList, function (tallyedicostobj) {
			if(!tallyedicostobj.journalNo) {
            	tallyedicostobj.otheraccountcheckap=$scope.estimates.tallyedicalcostcheckap;
			}
        });
    }

   // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)

   $scope.ittChargesCostApCheckAll =function(){
      if ($scope.estimates.ittchargescalcostcheckap) {
        $scope.estimates.ittchargescalcostcheckap = true;
      } else {
        $scope.estimates.ittchargescalcostcheckap = false;
      }
      angular.forEach($scope.estimates.ittChargesCostList, function (ittchargescostobj) {
		if(!ittchargescostobj.journalNo) {
          	ittchargescostobj.otheraccountcheckap = $scope.estimates.ittchargescalcostcheckap;
		 }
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
		if(!lashingUnlashingobj.journalNo) {
          	lashingUnlashingobj.otheraccountcheckap = $scope.estimates.lashingunlashingcalcostcheckap;
		 }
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
		if(!dardanellesobj.journalNo) {
          dardanellesobj.otheraccountcheckap = $scope.estimates.dardanellescalcostcheckap;
		 }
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
		if(!portchangechargeobj.journalNo) {
          portchangechargeobj.otheraccountcheckap = $scope.estimates.portchangechargecalcostcheckap;
		  }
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
		if(!stateAgentEmptyMonitoringobj.journalNo) {
   	   		stateAgentEmptyMonitoringobj.otheraccountcheckap = $scope.estimates.stateagentemptymonitoringcalcostcheckap;
	   }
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
		if(!portchangechargeobj.journalNo) {
          portchangechargeobj.otheraccountcheckap = $scope.estimates.freightTaxListChargecheckap;
		  }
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
		if(!portchangechargeobj.journalNo) {
          portchangechargeobj.otheraccountcheckap = $scope.estimates.aqabaPortListChargecheckap;
		  }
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
		if(!suezcanaltransitchargescostobj.journalNo) {
          suezcanaltransitchargescostobj.otheraccountcheckap = $scope.estimates.suezcanaltransitchargescalcostcheckap;
		  }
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
		if(!reStowCostBudgetedObj.journalNo) {
          reStowCostBudgetedObj.otheraccountcheckap = $scope.estimates.restowcostbudgetedcalcostcheckap;
		  }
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
		if(!ittCostBudgetedObj.journalNo) {
          ittCostBudgetedObj.otheraccountcheckap = $scope.estimates.ittcostbudgetedcalcostcheckap;
		  }
      });
   }

   // END
   
   

    
    //Lashing
$scope.lashingCostApCheckAll =function(){
        
        if ($scope.estimates.lascalcostcheckap) {
            $scope.estimates.lascalcostcheckap = true;
        } else {
            $scope.estimates.lashcalcostcheckap = false;
        }
        angular.forEach($scope.estimates.lashCostList, function (lashcostobj) {
			if(!lashcostobj.journalNo) {
           		lashcostobj.otheraccountcheckap=$scope.estimates.lascalcostcheckap;
			}
        });
    }

$scope.overtimeCostApCheckAll =function(){
    
    if ($scope.estimates.overtimecalcostcheckap) {
        $scope.estimates.overtimecalcostcheckap = true;
    } else {
        $scope.estimates.overtimecalcostcheckap = false;
    }
    angular.forEach($scope.estimates.overtimeCostList, function (overtimecostobj) {
		if(!overtimecostobj.journalNo) {
        	overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
		}
    });
}

	$scope.portWiseVlsfoApCheckAll =function(){
	    if ($scope.estimates.portWiseVlsfoCheckAp) {
	      $scope.estimates.portWiseVlsfoCheckAp = true;
	    } else {
	      $scope.estimates.portWiseVlsfoCheckAp = false;
	    }
	    angular.forEach($scope.estimates.portWiseVlsfoList, function (obj) {
			if(!obj.journalNo) {
	        obj.otheraccountcheckap = $scope.estimates.portWiseVlsfoCheckAp;
			  }
	    });
	 }
	
	 $scope.portWiseLsmgoApCheckAll =function(){
	    if ($scope.estimates.portWiseLsmgoCheckAp) {
	      $scope.estimates.portWiseLsmgoCheckAp = true;
	    } else {
	      $scope.estimates.portWiseLsmgoCheckAp = false;
	    }
	    angular.forEach($scope.estimates.portWiseLsmgoList, function (obj) {
			if(!obj.journalNo) {
	        obj.otheraccountcheckap = $scope.estimates.portWiseLsmgoCheckAp;
			  }
	    });
	 }
    
    
    //AGENCY CCRC
    

    $scope.agencycrcCostApCheckAll =function(){
        
        if ($scope.estimates.agencycostcheckap) {
            $scope.estimates.agencycostcheckap = true;
        } else {
            $scope.estimates.agencycostcheckap = false;
        }
        angular.forEach($scope.estimates.agencycrcCostList, function (agencycrccostobj) {
			if(!agencycrccostobj.journalNo) {
            	agencycrccostobj.otheraccountcheckap=$scope.estimates.agencycostcheckap;
			}
        });
    }
    

    
    
    $scope.jvcostAccountPosting =function(){
       
        
        if(($scope.estimates.chartercostcheck == undefined || $scope.estimates.chartercostcheck ==false) && 
		   ($scope.estimates.reeferAllowancecostcheck == undefined || $scope.estimates.reeferAllowancecostcheck ==false) &&
           ($scope.estimates.bunkercostcheck == undefined || $scope.estimates.bunkercostcheck ==false) &&
           ($scope.estimates.portcostcheck == undefined || $scope.estimates.portcostcheck ==false) &&
           ($scope.estimates.agentcostcheck == undefined || $scope.estimates.agentcostcheck ==false) &&
           ($scope.estimates.monitoringcostcheck == undefined || $scope.estimates.monitoringcostcheck ==false) &&
           ($scope.estimates.misccostcheck == undefined || $scope.estimates.misccostcheck ==false) &&
           ($scope.estimates.misccalcostcheck == undefined || $scope.estimates.misccalcostcheck ==false) &&
           ($scope.estimates.audicalcostcheck == undefined || $scope.estimates.audicalcostcheck ==false) &&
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
           ($scope.estimates.agencycalcostcheck == undefined || $scope.estimates.agencycalcostcheck ==false) &&
           ($scope.estimates.insuranceCheckAllJv == undefined || $scope.estimates.insuranceCheckAllJv ==false) &&
           ($scope.estimates.thccostcheck == undefined || $scope.estimates.thccostcheck ==false ) &&
           ($scope.estimates.portWiseCharterHireCheckAp == undefined || $scope.estimates.portWiseCharterHireCheckAp ==false) &&
           ($scope.estimates.ipcostcheck == undefined || $scope.estimates.ipcostcheck ==false)){
            logger.logError("Please select cost to generate JV");
            return  ;
        }
        
        var totalamount=0;
        
		    // Only add main charter hire cost if Port Wise data DOES NOT exist
		    if($scope.estimates.chartercostcheck==true && (!$scope.estimates.portWiseCharterHireCost || $scope.estimates.portWiseCharterHireCost.length === 0)){
		        totalamount=totalamount+parseFloat($scope.charterHireCost);
		    }  
		    if($scope.estimates.misccalcostcheck==true){
                totalamount=totalamount+parseFloat($scope.miscCalCost);
            } 
			if($scope.estimates.reeferAllowancecostcheck==true){
                totalamount=totalamount+parseFloat($scope.reeferAllowanceCost);
            }  
            if($scope.estimates.audicalcostcheck==true){
                totalamount=totalamount+parseFloat($scope.audiCalCost);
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
            if($scope.estimates.tsCostPrivateVendorcalcostcheck==true){
                totalamount=totalamount+parseFloat($scope.tsCostPrivateVendorTotal);
            }
            if($scope.estimates.lascalcostcheck==true){
                totalamount=totalamount+parseFloat($scope.lashCostTotal);
            }
            if($scope.estimates.overtimecalcostcheck==true){
                totalamount=totalamount+parseFloat($scope.overtimeCostTotal);
            }
            if($scope.estimates.agencycostcheck==true){
                totalamount=totalamount+parseFloat($scope.agencyCostTotal);
            }
            
            if($scope.estimates.portWiseVlsfoCheckAp==true){
                totalamount=totalamount+parseFloat($scope.portWiseVlsfoTotal);
            }
            if($scope.estimates.portWiseLsmgoCheckAp==true){
                totalamount=totalamount+parseFloat($scope.portWiseLsmgoTotal);
            }
            if($scope.estimates.portWiseCharterHireCheckAp==true){
                totalamount = totalamount + parseFloat($scope.portWiseCharterHireTotal);
            }
            
            if($scope.estimates.bunkercostcheck==true){
                totalamount=totalamount+parseFloat($scope.bunkerCostTotal) ;
            }  if($scope.estimates.portcostcheck==true){
                totalamount=totalamount+parseFloat($scope.portCostTotal) ;
            }  if($scope.estimates.agentcostcheck==true){
                totalamount=totalamount+parseFloat($scope.agentCostTotal) ;
            }  if($scope.estimates.monitoringcostcheck==true){
                totalamount=totalamount+parseFloat($scope.monitoringCostTotal) ;    
            } if($scope.estimates.misccostcheck==true){
                totalamount=totalamount+parseFloat($scope.miscCostTotal) ;    
            } if($scope.estimates.thccostcheck==true){
                totalamount=totalamount+parseFloat($scope.thcCostTotal) ;
            }
            if($scope.estimates.ipcostcheck==true){
                totalamount=totalamount+parseFloat($scope.ipCostTotal) ;
            }
            
            if($scope.insuranceCheckAllJv==true){
                angular.forEach($scope.estimates.insuranceCostList, function(row, key){
                    
                    if(row.costType!='Charterers Liability Cover'){
                        totalamount=totalamount+parseFloat(row.bcAmount);
                    } 
                     
                });  
                
            } 
            angular.forEach($scope.estimates.otherCostList, function(value, key){
                
                if(value.otheraccountcheck != undefined && value.otheraccountcheck==true){
                    totalamount=totalamount+parseFloat(value.bcAmount);
                } 
                 
            });
            if($scope.estimates.vesselOperator != 'MARSALINER'){
                totalamount=totalamount+parseFloat($scope.estimates.actualRvDays)*200;
            }
               
            totalamount=  totalamount.toFixed(2);
        
        
        $http.post('app/jointvoureport/jvallocation?voyage='+$scope.estimates.voyageId+'&amount='+totalamount+'&jvDate='+$scope.estimates.jvDate).success(function(resultBean) {
            if(resultBean.success==true){
                logger.logSuccess(resultBean.message);
                if(resultBean.code!=''){
                    var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                    var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                    wnd.print();   
                }
                $location.path("/controlscreen/estimateList");
               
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
      /*      if(response.success==true){
                logger.logError(response.message);
            }*/
            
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
    $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    
 
    $scope.isOnlyPortWiseBunker_and_charterhireSelected = function() {
        var hasTargetBunkerSelected = false;

        // Helper to check if any row in a list is checked
        var isListChecked = function(list, amountKey) {
            if (!list || list.length === 0) return false;
            for (var i = 0; i < list.length; i++) {
                var amt = parseFloat(list[i][amountKey]);
                // Check if checked AND amount > 0 (meaning it's a valid row the user sees)
                if (list[i].otheraccountcheckap && !isNaN(amt) && amt > 0) {
                    return true;
                }
            }
            return false;
        };

        // 1. Check if ANY Port Wise VLSFO or LSMGO is selected (either header or row)
        if (($scope.portWiseVlsfoTotal > 0 && $scope.estimates.portWiseVlsfoCheckAp) || 
            ($scope.portWiseLsmgoTotal > 0 && $scope.estimates.portWiseLsmgoCheckAp) ||
            ($scope.portWiseCharterHireTotal > 0 && $scope.estimates.portWiseCharterHireCheckAp) ||
            isListChecked($scope.estimates.portWiseVlsfoList, 'bunker_cost') ||
            isListChecked($scope.estimates.portWiseLsmgoList, 'bunker_cost') ||
            isListChecked($scope.estimates.portWiseCharterHireCost, 'ch_cost'))
            
        {
            hasTargetBunkerSelected = true;
        }

        // If no Port Wise Bunker is selected, we shouldn't bypass the voyage closed validation
        if (!hasTargetBunkerSelected) {
            return false;
        }

        // 2. Ensure NO OTHER VISIBLE cost is checked.
        // (We only check the ones that actually exist in your JSP UI)
        
        // Check Charter Hire Cost
        if ($scope.charterHireCost > 0 && $scope.estimates.chartercostcheckap) return false;
        
        // Check Port Wise Charter Hire Cost
//        if ($scope.portWiseCharterHireTotal > 0 && isListChecked($scope.estimates.portWiseCharterHireCost, 'ch_cost')) return false;

        // Check Insurance Cost
        if ($scope.insuranceCostTotal > 0 && isListChecked($scope.estimates.insuranceCostList, 'bcAmount')) return false;

        // Passed all checks! ONLY Port Wise bunker is selected
        return true; 
    };
    
    
    $scope.hasUnapprovedPortWiseBunker = function() {
        var isValid = false;

        // 1. Check Port Wise VLSFO List
        if ($scope.estimates.portWiseVlsfoList && $scope.estimates.portWiseVlsfoList.length > 0) {
            for (var i = 0; i < $scope.estimates.portWiseVlsfoList.length; i++) {
                // If the row is CHECKED and DOES NOT have a JVPR No
                if ($scope.estimates.portWiseVlsfoList[i].otheraccountcheckap && 
                   (!$scope.estimates.portWiseVlsfoList[i].journalNo || $scope.estimates.portWiseVlsfoList[i].journalNo === '')) {
                    isValid = true;
                    break;
                }
            }
        }

        // 2. Check Port Wise LSMGO List
        if (!isValid && $scope.estimates.portWiseLsmgoList && $scope.estimates.portWiseLsmgoList.length > 0) {
            for (var i = 0; i < $scope.estimates.portWiseLsmgoList.length; i++) {
                // If the row is CHECKED and DOES NOT have a JVPR No
                if ($scope.estimates.portWiseLsmgoList[i].otheraccountcheckap && 
                   (!$scope.estimates.portWiseLsmgoList[i].journalNo || $scope.estimates.portWiseLsmgoList[i].journalNo === '')) {
                    isValid = true;
                    break;
                }
            }
        }

        // It will ALWAYS return true if an unapproved row is checked, ignoring all other tables.
        return isValid;
    };
    


    // NEW LOGIC
    
    $scope.openPortWiseBunkerPopup = function(bunkerType) {
        // Save the clicked type ('VLSFO' or 'LSMGO') to a scope variable
        $scope.currentBunkerType = bunkerType; 
        
        ngDialog.open({
            scope: $scope,
            template: 'portWiseBunkerPopupTemplate',
            className: 'ngdialog-theme-plain port-wise-bunker-dialog',
            showClose: false, 
            closeByDocument: false,
            closeByEscape: false
        });
    };

    $scope.closeBunkerPopup = function() {
        ngDialog.close();
    };

    $scope.approveBunkerFromPopup = function() {
        ngDialog.close();
        $scope.openDatePopup('Approve','saveapprove');
    };
    
    $scope.getUniqueValues = function(list, key) {
        if (!list || list.length === 0) return [];
        var values = [];
        angular.forEach(list, function(item) {
            if (item[key] && item[key] !== '' && values.indexOf(item[key]) === -1) {
                values.push(item[key]);
            }
        });
        return values; 
    };
    
    $scope.getSumApproved = function(list) {
        if (!list || list.length === 0) return null; 
        
        var total = 0;
        var hasApproved = false;
        
        angular.forEach(list, function(item) {
            if (item.journalNo && item.journalNo !== '' && item.bcAmountApproved) {
                total += parseFloat(item.bcAmountApproved);
                hasApproved = true;
            }
        });
        
        return hasApproved ? total : null; 
    };
    
$scope.isAnyCostChecked = function() {
        
        // 1. DEFINE THE HELPER FUNCTION FIRST
        var isListChecked = function(list, amountKey) {
            if (!list || list.length === 0) return false;
            for (var i = 0; i < list.length; i++) {
                var amt = parseFloat(list[i][amountKey]);
                // If it's checked and the row actually has an amount > 0
                if (list[i].otheraccountcheckap && !isNaN(amt) && amt > 0) {
                    return true;
                }
            }
            return false;
        };

        // 2. NOW EXECUTE THE CHECKS

        // Check Charter Hire Cost (Only visible single standalone checkbox)
        if ($scope.charterHireCost > 0 && $scope.estimates.chartercostcheckap) {
            return true;
        }
        
        // Check Port Wise Charter Hire Cost (Popup list)
        if ($scope.portWiseCharterHireTotal > 0 && isListChecked($scope.estimates.portWiseCharterHireCost, 'ch_cost')) {
            return true;
        }

        // Check Insurance Cost (Visible list using 'bcAmount')
        if ($scope.insuranceCostTotal > 0 && isListChecked($scope.estimates.insuranceCostList, 'bcAmount')) {
            return true;
        }
        
        // Check Port Wise Bunkers (Visible lists in popups using 'bunker_cost')
        if ($scope.portWiseVlsfoTotal > 0 && isListChecked($scope.estimates.portWiseVlsfoList, 'bunker_cost')) {
            return true;
        }
        if ($scope.portWiseLsmgoTotal > 0 && isListChecked($scope.estimates.portWiseLsmgoList, 'bunker_cost')) {
            return true;
        }

        // If it gets here, absolutely nothing valid is checked on the active UI
        return false;
    };
    
    $scope.portWiseCharterHireApCheckAll = function(){
        if ($scope.estimates.portWiseCharterHireCheckAp) {
          $scope.estimates.portWiseCharterHireCheckAp = true;
        } else {
          $scope.estimates.portWiseCharterHireCheckAp = false;
        }
        angular.forEach($scope.estimates.portWiseCharterHireCost, function (obj) {
            if(!obj.journalNo) {
            obj.otheraccountcheckap = $scope.estimates.portWiseCharterHireCheckAp;
              }
        });
     }
    
    $scope.openPortWiseCharterHirePopup = function() {
        ngDialog.open({
            scope: $scope,
            template: 'portWiseCharterHirePopupTemplate',
            className: 'ngdialog-theme-plain port-wise-bunker-dialog', 
            showClose: false, 
            closeByDocument: false,
            closeByEscape: false
        });
    };

    $scope.closeCharterHirePopup = function() {
        ngDialog.close();
    };

    $scope.approveCharterHireFromPopup = function() {
        ngDialog.close();
        $scope.openDatePopup('Approve','saveapprove');
    };
    
    $scope.hasUnapprovedPorts = function(list) {
        if (!list || list.length === 0) {
            return false;
        }
        // Returns true if at least one port has no journal voucher
        return list.some(function(row) {
            return !row.journalNo || row.journalNo === '';
        });
    };
    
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




app.controller('estimatesDateCtrl', function($scope, $rootScope,sharedProperties, 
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
			$('#approvebutton').attr('disabled', false);
		} else {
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
						if ($scope.estimates.method == "saveapprove") {
							$scope.saveEstimates($scope.estimates.operation);
							$('#approvebutton').attr('disabled', false);
							ngDialog.close();
						}
						if ($scope.estimates.method == "approve") {
							$scope.approveEstimates();
							ngDialog.close();
						}
						if ($scope.estimates.method == 'jvpost') {
							$scope.jvcostAccountPosting();
							$('#approvebutton').attr('disabled', false);
							ngDialog.close();
						}
					}
				}

			})
		}
	}
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});


/////////////////////////////////////////////



app.controller('estimatesViewCtrl', function($scope, $rootScope, $http, $location, logger,$stateParams,$filter,$controller,ngDialog) {
    $scope.vesselList = [];
     $scope.voyageList = [];
     $scope.currencyList = [];
     $scope.companyList = [];
     $scope.portList=[];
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
             expectedRvDays : '',
             actualRvDays : '',
             currencyCode : '',
             exchangeRate:'',
             companyCode : '',
             entryDate : '',
             currencyName:'',
             companyName:'',
             charterHireCost : 0,
			 reeferAllowanceCost: 0,
             miscCalCost : 0,
             miscCalCostRemarks :'',
             audiCalCost : 0,
             audiCalCostRemarks :'',
             termCost: 0,
             termCostRemarks:'',
             tallyCost: 0,
             tallyCostRemarks:'',
             lashCost: 0,
             overtimeCost: 0,
             lashCostRemarks:'',
             overtimeCostRemarks:'',
             agencymCost: 0,
             agencyCostRemarks:'',
             charterRemarks : '',          
			 reeferAllowanceRemarks: '',  
             fuelOilCost:0,
             fuelRemarks:'',            
             gasOilCost : 0,
             gastOilRemarks : '',  
             
             vlsfoCost: 0,
             lsmgoCost: 0,
             vlsfoRemarks: '',
             lsmgoRemarks: '',
             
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
             miscCostListNew:[],
             lashCostList:[],
             overtimeCostList:[],
             insuranceCostList:[],
             deletedEstDtl:[],
             thcCostList:[],
             ipastevedoringCostList :[],
             chartercostcheckap:false,
			 reeferAllowancecostcheckap: false,
             misccalcostcheckap:false,
             misccalcostcheck : false,
             audicalcostcheckap:false,
             audicalcostcheck : false,
             insuranceCheckAllAp:false,
             termcalcostcheckap:false,
             termcalcostcheck : false,
             tallycalcostcheckap:false,
             tallyedicalcostcheckap:false,
             ittchargescalcostcheckap:false,
             lashingunlashingcalcostcheckap:false,
             dardanellescalcostcheckap:false,
             portchangechargecalcostcheckap:false,
             freightTaxListChargecheckap:false,
           	 aqabaPortListChargecheckap:false,
             suezcanaltransitchargescalcostcheckap:false,
             restowcostbudgetedcalcostcheckap:false,
             ittcostbudgetedcalcostcheckap:false,
             stateagentemptymonitoringcalcostcheckap:false,
             tsCostPrivateVendorcalcostcheckap:false,
             lascalcostcheckap:false,
             lascalcostcheck:false,
             overtimecalcostcheckap:false,
             overtimecalcostcheck:false,
             tallycalcostcheck : false,
             tallyedicalcostcheck : false,
             ittchargescalcostcheck : false,
             lashingunlashingcalcostcheck : false,
             dardanellescalcostcheck : false,
             portchangechargecalcostcheck : false,
             freightTaxListChargecheck : false,
             aqabaPortListChargecheck : false,
             suezcanaltransitchargescalcostcheck:false,
             restowcostbudgetedcalcostcheck:false,
             ittcostbudgetedcalcostcheck:false,
             stateagentemptymonitoringcalcostcheck : false,
             tsCostPrivateVendorcalcostcheck : false,
             lascalcostcheck:false,
             overtimecalcostcheck:false,
             agencycalcostcheckap:false,
             agencycalcostcheck : false,
             chartercostcheck:false,  
			 reeferAllowancecostcheck: false,      
             bunkercostcheckap:false,
             fuelOilCostcheckap:false,
             gasOilCostcheckap:false,
             
             vlsfoCostcheckap:false,
             lsmgoCostcheckap:false,
             
             thccostcheckap:false,
             thciraqcostcheckap:false,
             bunkercostcheck:false,      
             portcostcheckap:false,
             portcostcheck:false,  
             ipcostcheck:false,
             thccostcheck:false,  
             agentcostcheckap:false,
             agentcostcheck:false,
             monitoringcostcheckap:false,
             monitoringcostcheck:false,
             misccostcheckap:false,
             misccostcheck:false,
             operation:'',
             voyCommenceDt:'',
             voyCompletionDt:'',
             jvDate:'',
             approvedDt:'',
             files:[],
             portWiseVlsfoList:[],
             portWiseLsmgoList:[],
             portWiseVlsfoCheckAp:false,
             portWiseLsmgoCheckAp:false,
             portWiseCharterHireCost: [],
             portWiseCharterHireCheckAp: false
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

     
     var date = day + "/" + month + "/" + year;
     //$scope.estimates.entryDate=date;
    // alert($stateParams.vesselCode);
     //alert($stateParams.voyageId);
     $scope.estimates.vesselCode=$stateParams.vesselCode;
     $scope.estimates.vesselName=$stateParams.vesselName;
     $scope.estimates.voyageId=$stateParams.voyageId;
     $scope.estimates.vesselOwner=$stateParams.vesselOwner;
     $scope.voyageCostingStatus=$stateParams.voyageCostingStatus;
     $scope.voyageClose = $stateParams.voyageClose;
     $scope.isdisabled=false;
     $scope.companydetails={};
     $http.get('app/commonUtility/companyName').success(function(datas) {
         $scope.companydetails = datas;
         if($scope.companydetails.text == 'C0001'){
             $scope.isdisabled=true;
         }
     }).error(function(datas) {
     });
     
     
     $scope.getDropDownValues = function(){
         $http.get('app/invoice/lpo/getAccountList').success(function(datas) {
             $scope.accountList = datas;
             if($scope.estimates.vesselOwner=='Third Party'){
                 $scope.addRow($scope.estimates.otherCostList)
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
                 $http.post('app/dashboard/getUserObj').success(function(comdatas){
                   //  $scope.estimates.companyCode=comdatas.companyCode;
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
     //$scope.getDropDownValues();
     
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
                     }).error(function(datas) {
                 }); 
             }
         });    
     }
    
     var frmData = new FormData();
     var filepaths;
     var dataFiles;
     $scope.saveEstimates = function(opr){
         console.log("Estimate save data");
         $scope.estimates.entryDate = $('#entryDate').val();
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
        
         console.log($scope.estimates);
         if($scope.estimates.companyCode==''){
             logger.logError("Please select company");
             $('#approvebutton').attr('disabled', false);
         }else  if($scope.estimates.entryDate==''){
             logger.logError("Please select entry date");
             $('#approvebutton').attr('disabled', false);
         }
         else if(otherCostValid){
             $('#approvebutton').attr('disabled', false);
             logger.logError(errorMsg);
         }else{        
         if($scope.isEdit==false){
             $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
                 if(resultBean.success){
             $http.post('app/estimates/save',$scope.estimates).success(function(resultBean) {
                 $('#approvebutton').attr('disabled', false);
                 if (resultBean.success) {
                     logger.logSuccess(resultBean.message);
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
                    
                     $location.path("/controlscreen/estimateList");
                 } else {
                     logger.logError(resultBean.message);
                 }
             }).error(function(data) {
                 logger.logError("Unable to Save");
             });
             
                 }else {
                 logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
             }
           
             }).error(function(data) {
                 logger.logError("Unable to Approve");
             });
         }else{
             $http.post('app/estimates/update',$scope.estimates).success(function(resultBean) {
                 if (resultBean.success) {
                     logger.logSuccess(resultBean.message);
                     if(resultBean.code!=null){
                     if(resultBean.code!='' && opr=='Approve'){
                         
                         var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                         var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                         wnd.print();   
                     }
                     }
                     
                     if($scope.estimates.files != null && $scope.estimates.files.length != undefined && $scope.estimates.files.length != null && $scope.estimates.files.length > 0){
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
                     }
                     $location.path("/controlscreen/estimateList");
                 } else {
                     logger.logError(resultBean.message);
                 }
             }).error(function(data) {
                 logger.logError("Unable to Update");
             });
         }
         }
         
     };
  
  $scope.openDatePopup = function(opr,method){
      $scope.estimates.operation=opr;
      $('#approvebutton').attr('disabled', true);
          if(method=='approve' || method=='jvpost' || method=='saveapprove'){
          $scope.estimates.method=method;
                 ngDialog.open({
             scope : $scope,
             template : 'estimateacctposting',
             controller : $controller('estimatesDateCtrl', {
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
               $scope.saveEstimates(opr);
      }
     }
    
     $scope.approveEstimates = function(){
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
             $('#approvebutton').attr('disabled', false);
         }else if($scope.estimates.entryDate==''){
             logger.logError("Entry date is empty unable to approve!");
             $('#approvebutton').attr('disabled', false);
         }   else if(otherCostValid){
             logger.logError(errorMsg);
             $('#approvebutton').attr('disabled', false);
         }else{ 
             $http.post('app/estimates/checkShiftBooking',$scope.estimates).success(function(resultBean) {
             if(resultBean.success){
                 $http.post('app/estimates/approve',$scope.estimates).success(function(resultBean) {
                     $('#approvebutton').attr('disabled', false);
                     if (resultBean.success) {
                      
                         logger.logSuccess(resultBean.message);
                        
                         if(resultBean.code!=''){
                             $location.path("/controlscreen/estimateList");
                             var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                             var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                             wnd.print();   
                         }
                       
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
     $scope.approveThirdPartyEstimates = function(){
         console.log("Estimate Approve data");
         $scope.estimates.entryDate = $('#entryDate').val();
         console.log($scope.estimates); 
         if($scope.estimates.companyCode==''){
             logger.logError("Please select company");
         }else if($scope.estimates.entryDate==''){
             logger.logError("Entry date is empty unable to approve!");
         }else{   
             $http.post('app/estimates/approveThirdParty',$scope.estimates).success(function(resultBean) {
                 if (resultBean.success) {
                     logger.logSuccess("Estimates Approved Successfully.");
                     if(resultBean.code!=''){
                         var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                         var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                         wnd.print();   
                     }
                     $location.path("/controlscreen/estimateList");
                 } else {
                     logger.logError(resultBean.message);
                 }
             }).error(function(data) {
                 logger.logError("Unable to Approve");
             });
         }
     };
     $scope.saveEstimatesThirdParty = function(){
         console.log("Estimate save data");
         $scope.estimates.entryDate = $('#entryDate').val();
         console.log($scope.estimates);
         if($scope.estimates.entryDate==''){
             logger.logError("Please select entry date");
         }else{        
         if($scope.isEdit==false){
             $http.post('app/estimates/saveThirdParty',$scope.estimates).success(function(resultBean) {
                 if (resultBean.success) {
                     logger.logSuccess("Estimates Saved Successfully.");
                     if(resultBean.code!=''){
                         var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                         var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                         wnd.print();   
                     }
                     $location.path("/controlscreen/estimateList");
                 } else {
                     logger.logError(resultBean.message);
                 }
             }).error(function(data) {
                 logger.logError("Unable to Save");
             });
         }else{
             $http.post('app/estimates/updateThirdParty',$scope.estimates).success(function(resultBean) {
                 if (resultBean.success) {
                     logger.logSuccess("Estimates Updated Successfully.");
                     if(resultBean.code!=''){
                         var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                         var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                         wnd.print();   
                     }
                     $location.path("/controlscreen/estimateList");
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
         //$scope.estimates.sectorName = ''
        // $scope.estimates.sectorCode = ''
         $scope.voyageList = [];
         if(newValue != ''){
             if($scope.estimates.vesselCode!=null && $scope.estimates.vesselCode!=''){
             //$scope.getVoyage($scope.estimates.vesselCode);
             }
         }
     });
     
     $scope.getVoyage = function(){
         $http.post('app/estimates/voyage',$scope.estimates.vesselCode).success(function(resultBean) {
             if (resultBean.success == false) {
                 logger.logError(resultBean.message);
             } else {
                 $scope.voyageList = resultBean.voyageList;
             }
         }).error(function(data) {
             logger.logError("Please try again later.");
         });
     };
     
     $scope.$watch('estimates.voyageId', function(newValue, oldValue) {
         //$scope.estimates.sectorName = ''
        // $scope.estimates.sectorCode = ''
         $scope.portList=[];
        
         if(newValue != ''){
             
            // $scope.voyageHeaderdetails($stateParams.voyageParam);
             
            if($scope.operation=='view'){
                
                $scope.getVoyageDetailsView(); 
                //$scope.getPort();
            
            }else{
                
               
                $scope.getVoyageDetails();
                ////$scope.getPort();
            }
          
            
         }
     });
     
     
     //get header details
     
     $scope.voyageHeaderdetails = function(voyage){
         if(($scope.estimates.voyageId!=null && $scope.estimates.voyageId!='') ||
                 (voyage!=null && voyage!='') ){
             
             var voyage1="";
             if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
              
                 voyage1=$scope.estimates.voyageId;
                 
             }else if(voyage!=null && voyage!=''){
                 
                 voyage1=voyage;
             }
           
          $http.post('app/estimates/voyageHeaderdetails',voyage1).success(function(resultBean) {
              console.log("estimate dtl");
              console.log(resultBean.estimates);
              if (resultBean.success == false) {
                  logger.logError(resultBean.message);
              } else { console.log("after set calling header");
              
              $scope.estimates.vesselName=$stateParams.vesselParam;
              $scope.estimates.voyageId=voyage1;
              $scope.estimates.sectorName = resultBean.estimates.sectorName;
              $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
              $scope.estimates.activity = resultBean.estimates.activity;
              $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
              $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
              $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
              $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
              if($scope.estimates.chApprovedDt != "" && $scope.estimates.chApprovedDt != null ){
                  $scope.estimates.charterHireCost =  $scope.estimates.charterHireCost ;
                  $scope.estimates.charterHireCostApproved =  $scope.estimates.charterHireCostApproved ;
             }else{
             $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
             $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
             }
			 

			  if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
			      $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
			      $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
			 }else{
			      $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
			      $scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
			 }
              
              if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                  $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                  $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
             }else{
             $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
             $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
             $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

             }

              if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                  $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                  $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
             }else{
             $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
             $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
             $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
             $scope.estimates.portSequence= resultBean.estimates.portSequence;
             $scope.estimates.port= resultBean.estimates.port;

             }
         
              $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
              $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
              $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
               $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
               
              }
          }).error(function(data) {
              logger.logError("Please try again later.");
          });
        }
      
      };
     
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
         
         console.log("Call refresh");
         
        var msg=false;
        var url = 'app/portTariffDetails/refreshCosting?voyage=' + $scope.estimates.voyageId +'&vessel=' + $scope.estimates.vesselCode ;
         //var url = 'app/portTariffDetails/refresh?voyage=' + $scope.estimates.voyageId +'&vessel=' + $scope.estimates.vesselCode ;
         $http.get(url).success(function(datas) {
          
             var url ='app/estimates/refresh?voyage='+$scope.estimates.voyageId;
             $http.get(url).success(function(datass) {
               var url = 'voyageCosting/exportExcel?voyage=' + $scope.estimates.voyageId +'&revenueParam=FALSE' ;
                 $http.get(url).success(function(data) {
                   
                     if (data.success == true) {
                         $scope.calledit();
                        $scope.getVoyageDetails1();
                        logger.logSuccess("Refreshed successfully!");
                     }else{
                         $scope.calledit();
                         $scope.getVoyageDetails1();
                         logger.logSuccess("Refreshed successfully!");
                     }
                   }).error(function(data) {
                       $scope.calledit();
                    $scope.getVoyageDetails1();
                    logger.logError("Error Please Try Again 1");
                 });
                 
             }).error(function(datass) {
                 msg=true;
                 $scope.calledit();
                 $scope.getVoyageDetails1();
                 logger.logError("Please try again later.2");
             });
            
         }).error(function(data) {
             msg=true;
             logger.logError("Please try again later.3");
         }); 
         
         
     }
     
     $scope.getVoyageDetails = function(){
         if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
//             if(!$scope.isEdit){    
//                 $scope.refreshCosting();
//             }else{
//                 $scope.refreshCosting();
//                 $scope.getVoyageDetails1();
//             }
             $scope.getVoyageDetails1();
         }
         
         }
     
     
     $scope.getVoyageDetailsView = function(){
         if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
//             if(!$scope.isEdit){    
//                 $scope.refreshCosting();
//             }else{
//                 $scope.refreshCosting();
//                 $scope.getVoyageDetails1();
//             }
             $scope.getVoyageDetails1View();
         }
         
         }
     
     
     
     $scope.getVoyageDetails1View = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
        	var estimateCode = $stateParams.estimateCode;
         $http.post('app/estimates/voyagedetailsView?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit  + '&estimateCode=' + estimateCode).success(function(resultBean) {
             console.log("estimate dtl");
             console.log(resultBean.estimates);
             if (resultBean.success == false) {
                 logger.logError(resultBean.message);
             } else {
                 console.log("after set calling watch");

                 $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                 $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;
                 $scope.estimates.portWiseCharterHireCost = resultBean.portWiseCharterHireCost;
                 $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                 
                 $scope.estimates.sectorName = resultBean.estimates.sectorName;
                 $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                 $scope.estimates.activity = resultBean.estimates.activity;
                 $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                 $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                 //$scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                 //$scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                 if($scope.estimates.chApprovedDt != "" && $scope.estimates.chApprovedDt != null ){
                     $scope.estimates.charterHireCost =  $scope.estimates.charterHireCost ;
                     $scope.estimates.charterHireCostApproved =  $scope.estimates.charterHireCostApproved ;
                }else{
                $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
                }
                 
              // vlsfo & lsmgo
                 $scope.estimates.jvNoVLSFO = resultBean.estimates.jvNoVLSFO;
                 $scope.estimates.bukVLSFOApprovedDt = resultBean.estimates.bukVLSFOApprovedDt;

                 $scope.estimates.jvNoLSMGO = resultBean.estimates.jvNoLSMGO;
                 $scope.estimates.bukLSMGOApprovedDt = resultBean.estimates.bukLSMGOApprovedDt;
                 
				 if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
				     $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
				     $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
				}else{
					$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
				}
                 
                 
                 if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                     $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                     $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
                }else{
                $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

                }
                 
                 

                 if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                     $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                     $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
                }else{
                $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                $scope.estimates.portSequence= resultBean.estimates.portSequence;
                $scope.estimates.port= resultBean.estimates.port;

                }
                 
                 /*
                 if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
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

                }
                 */
                
                 //$scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                 
                 //12-01-2017
                // $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                 $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                // $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                 $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                 
                 
                 $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                
                  $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                 
                 
                 //05-04-2017
                 $scope.insusample = resultBean.insuranceCostList;
                 
                 console.log($scope.insusample);
                 
                 $scope.insuranceCostList = [];
                 //$scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                 
                 debugger;
                 angular.forEach(resultBean.insuranceCostList, function(insuranceCostList){
                     var isAdd = true;
                     angular.forEach($scope.estimates.insuranceCostList, function(insuranceCost){
                         if(insuranceCost.costType == insuranceCostList.costType && insuranceCost.journalNo!=null && insuranceCost.journalNo!=""){
                             isAdd = false;
                             $scope.insuranceCostList.push(insuranceCost);
                         }                        
                     });
                     if(isAdd){
                         $scope.insuranceCostList.push(insuranceCostList);
                     }                    
                     console.log($scope.estimates.insuranceCostList);
                 });
                 $scope.estimates.insuranceCostList=$scope.insuranceCostList;
                 
                 if(!$scope.isEdit){
                     $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                     $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
					 $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					 $scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
                     $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                     $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                     $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;
                     
                     $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                     $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                     $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                     
                     
                    /* $scope.estimates.termCost = resultBean.estimates.termCost;
                     $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                     

                     $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                     $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                     

                     $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                     $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                     
                     $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                     $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
                     $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                     $scope.estimates.fuelOilCostApproved= resultBean.estimates.fuelOilCostApproved;
                     $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                     $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                     $scope.estimates.gasOilCostApproved= resultBean.estimates.gasOilCostApproved;
                     $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                     
                     $scope.estimates.vlsfoCost= resultBean.estimates.vlsfoCost;
                     $scope.estimates.vlsfoCostApproved= resultBean.estimates.vlsfoCostApproved;
                     $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                     $scope.estimates.lsmgoCost= resultBean.estimates.lsmgoCost;
                     $scope.estimates.lsmgoCostApproved= resultBean.estimates.lsmgoCostApproved;
                     $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                     
                     
                     $scope.estimates.portCost= resultBean.estimates.portCost;
                     $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                     $scope.estimates.portCostList=resultBean.portCostList;
                     $scope.estimates.agencyCostList=resultBean.agencyCostList;
                     $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                     $scope.estimates.miscCostListNew=resultBean.miscCostListNew;
                     $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                     $scope.estimates.thcCostList=resultBean.thcCostList;
                     //$scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                     $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;                    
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
                     $scope.estimates.lashCostList=resultBean.lashCostList;
                     $scope.estimates.overtimeCostList=resultBean.overtimeCostList;
                     
                     $scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					 $scope.estimates.aqabaPortListChargeList = resultBean.aqabaportListChargeList;


                     $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                     $scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                     $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                     $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;

                    
                     console.log("Port cost");
                     console.log(resultBean);
                 }else{
                     
                 }
                 $scope.checkAll($scope.estimates.vesselOperator );
                 $scope.totalCal('','all');
             }
         }).error(function(data) {
             logger.logError("Please try again later.");
         });
       }
     
     };
     
     
     

     
     $scope.getVoyageDetails1 = function(){
        if($scope.estimates.voyageId!=null && $scope.estimates.voyageId!=''){
          
        	var estimateCode = $stateParams.estimateCode;
        	
         $http.post('app/estimates/voyagedetailsNew1?voyageId=' + $scope.estimates.voyageId + '&isEdit=' + $scope.isEdit + '&estimateCode=' + estimateCode).success(function(resultBean) {
             console.log("estimate dtl");
             console.log(resultBean.estimates);
             if (resultBean.success == false) {
                 logger.logError(resultBean.message);
             } else {
                 console.log("after set calling watch");
                 
                 $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                 $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;
                 $scope.estimates.portWiseCharterHireCost = resultBean.portWiseCharterHireCost;
                 
                 $scope.estimates.sectorName = resultBean.estimates.sectorName;
                 $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                 $scope.estimates.activity = resultBean.estimates.activity;
                 $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;
                 $scope.estimates.vesselOpeatorAcctCode=resultBean.estimates.vesselOpeatorAcctCode;
                 $scope.estimates.voyCommenceDt = resultBean.estimates.voyCommenceDt;
                 $scope.estimates.voyCompletionDt = resultBean.estimates.voyCompletionDt;
                 if($scope.estimates.chApprovedDt != "" && $scope.estimates.chApprovedDt != null ){
                     $scope.estimates.charterHireCost =  $scope.estimates.charterHireCost ;
                     $scope.estimates.charterHireCostApproved =  $scope.estimates.charterHireCostApproved ;
                }else{
                $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
                }
                 
//                 lsmgo & vlsfo
                 $scope.estimates.jvNoVLSFO = resultBean.estimates.jvNoVLSFO;
                 $scope.estimates.bukVLSFOApprovedDt = resultBean.estimates.bukVLSFOApprovedDt;

                 $scope.estimates.jvNoLSMGO = resultBean.estimates.jvNoLSMGO;
                 $scope.estimates.bukLSMGOApprovedDt = resultBean.estimates.bukLSMGOApprovedDt;
                 

				 if($scope.estimates.reeferAllowanceApprovedDt != "" && $scope.estimates.reeferAllowanceApprovedDt != null ){
				     $scope.estimates.reeferAllowanceCost =  $scope.estimates.reeferAllowanceCost ;
				     $scope.estimates.reeferAllowanceCostApproved =  $scope.estimates.reeferAllowanceCostApproved ;
				}else{
					$scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					$scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
				}
                 
                 if($scope.estimates.miscApprovedDt != "" && $scope.estimates.miscApprovedDt != null ){
                     $scope.estimates.miscCalCost =  $scope.estimates.miscCalCost ;
                     $scope.estimates.miscCalCostApproved =  $scope.estimates.miscCalCostApproved ;
                }else{
                $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;

                }
                 
                 

                 if($scope.estimates.audiApprovedDt != "" && $scope.estimates.audiApprovedDt != null ){
                     $scope.estimates.audiCalCost =  $scope.estimates.audiCalCost ;
                     $scope.estimates.audiCalCostApproved =  $scope.estimates.audiCalCostApproved ;
                }else{
                $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                $scope.estimates.portSequence= resultBean.estimates.portSequence;
                $scope.estimates.port= resultBean.estimates.port;

                }
                 
                 /*
                 if($scope.estimates.termApprovedDt != "" && $scope.estimates.termApprovedDt != null ){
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

                }
                 */
                
                 //$scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                 
                 //12-01-2017
                // $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                 $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                // $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                 $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                 
                 
                 $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                  $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                 
                 //05-04-2017
                 $scope.insusample = resultBean.insuranceCostList;
                 
                 console.log($scope.insusample);
                 
                 $scope.insuranceCostList = [];
                 //$scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                 
                 debugger;
                 angular.forEach(resultBean.insuranceCostList, function(insuranceCostList){
                     var isAdd = true;
                     angular.forEach($scope.estimates.insuranceCostList, function(insuranceCost){
                         if(insuranceCost.costType == insuranceCostList.costType && insuranceCost.journalNo!=null && insuranceCost.journalNo!=""){
                             isAdd = false;
                             $scope.insuranceCostList.push(insuranceCost);
                         }                        
                     });
                     if(isAdd){
                         $scope.insuranceCostList.push(insuranceCostList);
                     }                    
                     console.log($scope.estimates.insuranceCostList);
                 });
                 $scope.estimates.insuranceCostList=$scope.insuranceCostList;
                 
                 if(!$scope.isEdit){
                     $scope.estimates.charterHireCost = resultBean.estimates.charterHireCost;
                     $scope.estimates.charterHireCostApproved = resultBean.estimates.charterHireCostApproved;
					 $scope.estimates.reeferAllowanceCost = resultBean.estimates.reeferAllowanceCost;
					 $scope.estimates.reeferAllowanceCostApproved = resultBean.estimates.reeferAllowanceCostApproved;
                     $scope.estimates.miscCalCost = resultBean.estimates.miscCalCost;
                     $scope.estimates.miscCalCostApproved = resultBean.estimates.miscCalCostApproved;
                     $scope.estimates.miscCalCostRemarks= resultBean.estimates.miscCalCostRemarks;
                     
                     $scope.estimates.audiCalCost = resultBean.estimates.audiCalCost;
                     $scope.estimates.audiCalCostApproved = resultBean.estimates.audiCalCostApproved;
                     $scope.estimates.audiCalCostRemarks= resultBean.estimates.audiCalCostRemarks;
                     
                     
                    /* $scope.estimates.termCost = resultBean.estimates.termCost;
                     $scope.estimates.termCostRemarks= resultBean.estimates.termCostRemarks;
                     

                     $scope.estimates.tallyCost = resultBean.estimates.tallyCost;
                     $scope.estimates.tallyCostRemarks= resultBean.estimates.tallyCostRemarks;
                     

                     $scope.estimates.agencymCost = resultBean.estimates.agencymCost;
                     $scope.estimates.agencyCostRemarks= resultBean.estimates.agencyCostRemarks;*/
                     
                     $scope.estimates.charterRemarks= resultBean.estimates.charterRemarks;
                     $scope.estimates.reeferAllowanceRemarks= resultBean.estimates.reeferAllowanceRemarks;
                     $scope.estimates.fuelOilCost= resultBean.estimates.fuelOilCost;
                     $scope.estimates.fuelOilCostApproved= resultBean.estimates.fuelOilCostApproved;
                     $scope.estimates.fuelRemarks= resultBean.estimates.fuelRemarks;
                     $scope.estimates.gasOilCost= resultBean.estimates.gasOilCost;
                     $scope.estimates.gasOilCostApproved= resultBean.estimates.gasOilCostApproved;
                     $scope.estimates.gastOilRemarks= resultBean.estimates.gastOilRemarks;
                     
                     $scope.estimates.vlsfoCost= resultBean.estimates.vlsfoCost;
                     $scope.estimates.vlsfoCostApproved= resultBean.estimates.vlsfoCostApproved;
                     $scope.estimates.vlsfoRemarks= resultBean.estimates.vlsfoRemarks;
                     $scope.estimates.lsmgoCost= resultBean.estimates.lsmgoCost;
                     $scope.estimates.lsmgoCostApproved= resultBean.estimates.lsmgoCostApproved;
                     $scope.estimates.lsmgoRemarks= resultBean.estimates.lsmgoRemarks;
                     
                     $scope.estimates.portCost= resultBean.estimates.portCost;
                     $scope.estimates.portRemarks= resultBean.estimates.portRemarks;
                     $scope.estimates.portCostList=resultBean.portCostList;
                     $scope.estimates.agencyCostList=resultBean.agencyCostList;
                     $scope.estimates.monitoringCostList=resultBean.monitoringCostList;
                     $scope.estimates.miscCostListNew=resultBean.miscCostListNew;
                     $scope.estimates.insuranceCostList=resultBean.insuranceCostList;
                     $scope.estimates.thcCostList=resultBean.thcCostList;
                     $scope.estimates.actualRvDays = resultBean.estimates.actualRvDays;
                     $scope.estimates.expectedRvDays = resultBean.estimates.expectedRvDays;                    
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
                     $scope.estimates.lashCostList=resultBean.lashCostList;
                     $scope.estimates.overtimeCostList=resultBean.overtimeCostList;
                     
                     $scope.estimates.freightTaxListChargeList = resultBean.freightTaxListChargeList;
					 $scope.estimates.aqabaPortListChargeList = resultBean.aqabaportListChargeList;


                     $scope.estimates.agencycrcCostList=resultBean.agencycrcCostList;
                     $scope.estimates.tsCostPrivateVendorList=resultBean.tsCostPrivateVendorList;
                     $scope.estimates.portWiseVlsfoList=resultBean.portWiseBunkerConsumptionVSLFO;
                     $scope.estimates.portWiseLsmgoList=resultBean.portWiseBunkerConsumptionLSMGO;
                     
                    
                     console.log("Port cost");
                     console.log(resultBean);
                 }else{
                     
                 }
                 $scope.checkAll($scope.estimates.vesselOperator );
                 $scope.totalCal('','all');
             }
         }).error(function(data) {
             logger.logError("Please try again later.");
         });
       }
     
     };
     
  
     $scope.cancel = function() {
         $location.path("/controlscreen/estimateList");
   };
   
   $scope.checkEmpty=function(obj){
      
       if(obj=='' || obj==null || isNaN(obj) || obj==undefined){
           alert(obj);
           $scope.obj=0;
       }
   }
   
   $scope.totalCal = function(costType,all) {
       
       $scope.charterHireCost=0;$scope.reeferAllowanceCost = 0; $scope.bunkerCostTotal=0;$scope.miscCalCost=0; $scope.termCostTotal=0; $scope.tallyCostTotal=0;$scope.tallyEdiCostTotal=0;$scope.ittChargesCostTotal=0;$scope.lashingUnlashingTotal=0;$scope.dardanellesTotal=0;$scope.portChangeChargeTotal=0;$scope.stateAgentEmptyMonitoringTotal=0;$scope.freightTaxChargeTotal=0;$scope.aqabaCostChargeTotal=0;$scope.suezCanalTransitChargesTotal=0;$scope.reStowCostBudgetedTotal=0;$scope.ittCostBudgetedTotal=0;$scope.lashCostTotal=0;$scope.overtimeCostTotal=0; $scope.agencyCostTotal=0, $scope.tsCostPrivateVendorTotal =0;
       //$scope.audiCalCost=0;
       $scope.portCostTotal=0;$scope.agentCostTotal=0;$scope.monitoringCostTotal=0;$scope.miscCostTotal=0;$scope.insuranceCostTotal=0;$scope.otherCostTotal=0;$scope.thcCostTotal=0;$scope.ipCostTotal=0;
       $scope.portWiseVlsfoTotal=0; $scope.portWiseLsmgoTotal=0; $scope.portWiseCharterHireTotal=0;
       var pcTotal=0,acTotal=0,mfeeTotal=0,mpcfeeTotal=0,icTotal=0,ocTotal=0,bunkerCostTot=0,chcTotal=0,thcTotal=0,tecTotal=0,tallTotal=0,tallEdiTotal=0,ittChargeTotal=0,lashUnlashTotal=0,dardanellesChargeTotal=0,portChangeChargeFeeTotal=0,stateAgentEmptyMonitoringFeeTotal=0,freightTaxChargeFeeTotal=0,aqabaCostChargeFeeTotal=0,suezCanalTransitChargesFeeTotal=0,reStowCostBudgetedFeeTotal=0,ittCostBudgetedFeeTotal=0,lashTotal=0,overtimeTotal=0,agecnyTotal=0,ipTotal=0,tsCostPrivateVendorFeeTotal =0 ;
       var portWiseVlsfoFeeTotal=0, portWiseLsmgoFeeTotal=0, portWiseCharterHireFeeTotal=0;
       
       if(costType=='charter' || all=='all'){
           $scope.charterHireCost=parseFloat(($scope.estimates.charterHireCost=='')?0:$scope.estimates.charterHireCost) ;
       }

	   if(costType=='reeferAllowance' || all=='all'){
	       $scope.reeferAllowanceCost=parseFloat(($scope.estimates.reeferAllowanceCost=='')?0:$scope.estimates.reeferAllowanceCost) ;
	   }
       if(costType=='misc' || all=='all'){
           $scope.miscCalCost=parseFloat(($scope.estimates.miscCalCost=='')?0:$scope.estimates.miscCalCost)+
           parseFloat(($scope.estimates.audiCalCost=='')?0:$scope.estimates.audiCalCost);
           
       }
     /*  
       if(costType=='audit' || all=='all'){
           $scope.audiCalCost=parseFloat(($scope.estimates.audiCalCost=='')?0:$scope.estimates.audiCalCost) ;
       }*/
       if(costType=='bunker' || all=='all'){
           //alert(isNaN($scope.estimates.gasOilCost));
           $scope.bunkerCostTotal=parseFloat((($scope.estimates.gasOilCost=='')?0:$scope.estimates.gasOilCost) )+parseFloat(($scope.estimates.fuelOilCost=='')?0:$scope.estimates.fuelOilCost)
           +parseFloat(($scope.estimates.vlsfoCost=='')?0:$scope.estimates.vlsfoCost)+parseFloat(($scope.estimates.lsmgoCost=='')?0:$scope.estimates.lsmgoCost);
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
       
       if(costType=='Misc Port Cost' || all=='all'){
           angular.forEach($scope.estimates.miscCostListNew, function(value, key){
               if(value.bcAmount=='' || value.bcAmount=='NaN' || value.bcAmount==undefined){
                   mpcfeeTotal=mpcfeeTotal+parseFloat(0);
              }else{
                  mpcfeeTotal=mpcfeeTotal+parseFloat(value.bcAmount);
              }
           });
           $scope.miscCostTotal=mpcfeeTotal;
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
       
       // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT) 
       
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
	
	if(costType=='port wise vlsfo' || all=='all'){
	    angular.forEach($scope.estimates.portWiseVlsfoList, function(value, key){
	        if(value.bunker_cost=='' || value.bunker_cost=='NaN' || value.bunker_cost==undefined){
	            portWiseVlsfoFeeTotal=portWiseVlsfoFeeTotal+parseFloat(0);
	       }else{
	           portWiseVlsfoFeeTotal=portWiseVlsfoFeeTotal+parseFloat(value.bunker_cost);
	       }
	    });
	    $scope.portWiseVlsfoTotal = portWiseVlsfoFeeTotal;
	}
	
	if(costType=='port wise lsmgo' || all=='all'){
	    angular.forEach($scope.estimates.portWiseLsmgoList, function(value, key){
	        if(value.bunker_cost=='' || value.bunker_cost=='NaN' || value.bunker_cost==undefined){
	            portWiseLsmgoFeeTotal=portWiseLsmgoFeeTotal+parseFloat(0);
	       }else{
	           portWiseLsmgoFeeTotal=portWiseLsmgoFeeTotal+parseFloat(value.bunker_cost);
	       }
	    });
	    $scope.portWiseLsmgoTotal = portWiseLsmgoFeeTotal;
	}
	
	if(costType=='port wise charter hire' || all=='all'){
	    angular.forEach($scope.estimates.portWiseCharterHireCost, function(value, key){
	        if(value.ch_cost=='' || value.ch_cost=='NaN' || value.ch_cost==undefined){
	            portWiseCharterHireFeeTotal += parseFloat(0);
	       }else{
	           portWiseCharterHireFeeTotal += parseFloat(value.ch_cost);
	       }
	    });
	    $scope.portWiseCharterHireTotal = portWiseCharterHireFeeTotal;
	}
   

        $scope.estimatesTotal = ((isNaN($scope.charterHireCost) ? 0 : $scope.charterHireCost) + (isNaN($scope.reeferAllowanceCost) ? 0 : $scope.reeferAllowanceCost) + (isNaN($scope.miscCalCost) ? 0 : $scope.miscCalCost) + (isNaN($scope.bunkerCostTotal) ? 0 : $scope.bunkerCostTotal) + (isNaN($scope.portCostTotal) ? 0 : $scope.portCostTotal) + (isNaN($scope.agentCostTotal) ? 0 : $scope.agentCostTotal) + (isNaN($scope.monitoringCostTotal) ? 0 : $scope.monitoringCostTotal) + (isNaN($scope.insuranceCostTotal) ? 0 : $scope.insuranceCostTotal) + (isNaN($scope.thcCostTotal) ? 0 : $scope.thcCostTotal) + (isNaN($scope.ipCostTotal) ? 0 : $scope.ipCostTotal) + (isNaN($scope.termCostTotal) ? 0 : $scope.termCostTotal) + (isNaN($scope.audiCalCost) ? 0 : $scope.audiCalCost) + (isNaN($scope.tallyCostTotal) ? 0 : $scope.tallyCostTotal) + (isNaN($scope.lashCostTotal) ? 0 : $scope.lashCostTotal) + (isNaN($scope.overtimeCostTotal) ? 0 : $scope.overtimeCostTotal) + (isNaN($scope.agencyCostTotal) ? 0 : $scope.agencyCostTotal) + (isNaN($scope.tallyEdiCostTotal) ? 0 : $scope.tallyEdiCostTotal) + (isNaN($scope.ittChargesCostTotal) ? 0 : $scope.ittChargesCostTotal) + (isNaN($scope.lashingUnlashingTotal) ? 0 : $scope.lashingUnlashingTotal) + (isNaN($scope.dardanellesTotal) ? 0 : $scope.dardanellesTotal) + (isNaN($scope.portChangeChargeTotal) ? 0 : $scope.portChangeChargeTotal) + (isNaN($scope.portChangeChargeTotal) ? 0 : $scope.portChangeChargeTotal) + (isNaN($scope.freightTaxChargeTotal) ? 0 : $scope.freightTaxChargeTotal) + (isNaN($scope.aqabaCostChargeTotal) ? 0 : $scope.aqabaCostChargeTotal) + (isNaN($scope.suezCanalTransitChargesTotal) ? 0 : $scope.suezCanalTransitChargesTotal) + (isNaN($scope.reStowCostBudgetedTotal) ? 0 : $scope.reStowCostBudgetedTotal) + (isNaN($scope.ittCostBudgetedTotal) ? 0 : $scope.ittCostBudgetedTotal) + (isNaN($scope.stateAgentEmptyMonitoringTotal) ? 0 : $scope.stateAgentEmptyMonitoringTotal) + (isNaN($scope.tsCostPrivateVendorTotal) ? 0 : $scope.tsCostPrivateVendorTotal)).toFixed(2);

     };
     
     $scope.addRow = function(otherCostList) {
         var len =0;
      
         if($scope.estimates.otherCostList==null || $scope.estimates.otherCostList==undefined){
             $scope.estimates.otherCostList=[];
         }else{
             len = $scope.estimates.otherCostList.length;
         }
         var crAcct='',drAcct='';
       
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
                 slNo:0,
                 port:'',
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
         if($scope.operation=='approve'){
             url='app/estimates/view?estimateCode='+estimateCode;
         }
         else if ($scope.operation=='view'){
             
             url='app/estimates/viewNew?estimateCode='+estimateCode; 
             
         }
         $http.get(url).success(function(resultBean) {
             console.log("resultBean view or edit :::::::::::::::::::::::::");
             console.log(resultBean.estimates);
                 $scope.isEdit = true;
               //  $scope.editVoyage=resultBean.estimates.voyageId;
                // $scope.estimates1=resultBean.estimates;
                 $scope.estimates = resultBean.estimates;
                 $scope.estimates.sectorName = resultBean.estimates.sectorName;
                 $scope.estimates.sectorCode = resultBean.estimates.sectorCode;
                 $scope.estimates.activity = resultBean.estimates.activity;
                 $scope.estimates.vesselOperator = resultBean.estimates.vesselOperator;                
                 $scope.estimates.vesselOwner=vesselOwner;
             
                 $scope.checkAll($scope.estimates.vesselOperator);
                 console.log($scope.estimates);
                 
                 if (resultBean.estimates.files != null) {
                     angular.forEach(resultBean.estimates.files, function(value, index) {
                        
                        var dummy = value.filename;
                        
                        $scope.files.push({
                            filename :  value.filename,
                            filepath : value.filepath,
                            agentCorrectionId : ''
                        });

                        
                    });
                   
 }
              
         }).error(function(data) {
             console.log("data" + data);
         });
     }
     
     
     // call edit
     
     $scope.calledit = function() {
         
         if (estimateCode == undefined) {
             
             $scope.isEdit = false;
         } else {
     
     var url='app/estimates/edit?estimateCode='+estimateCode;
     if($scope.operation=='approve'){
         url='app/estimates/view?estimateCode='+estimateCode;
     }
     else if ($scope.operation=='view'){
         
         url='app/estimates/viewNew?estimateCode='+estimateCode; 
         
     }
     $http.get(url).success(function(resultBean) {
         console.log("resultBean view or edit :::::::::::::::::::::::::");
         console.log(resultBean.estimates);
             $scope.isEdit = true;
           //  $scope.editVoyage=resultBean.estimates.voyageId;
            // $scope.estimates1=resultBean.estimates;
             $scope.estimates = resultBean.estimates;
             
             $scope.estimates.vesselOwner=vesselOwner;
         
             $scope.checkAll($scope.estimates.vesselOperator);
             console.log($scope.estimates);
             
             if (resultBean.estimates.files != null) {
                 angular.forEach(resultBean.estimates.files, function(value, index) {
                    
                    var dummy = value.filename;
                    
                    $scope.files.push({
                        filename :  value.filename,
                        filepath : value.filepath,
                        agentCorrectionId : ''
                    });

                    
                });
               
 }
          
     }).error(function(data) {
         console.log("data" + data);
     });
     
     $scope.checkAll($scope.estimates.vesselOperator );
     $scope.totalCal('','all');
     
     }
     
     };
     
     // end call
     
     
     $scope.checkAll =function(vesselOperator){
         $scope.estimates.chartercostcheck=true;
         $scope.estimates.reeferAllowancecostcheck=true;
         $scope.estimates.misccalcostcheck=true;
         $scope.estimates.audicalcostcheck=true;
         $scope.estimates.termcalcostcheck=true;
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
         $scope.estimates.lascalcostcheck=true;
         $scope.estimates.overtimecalcostcheck=true;

         $scope.estimates.agencycalcostcheck=true;
         $scope.estimates.bunkercostcheck=true;
         $scope.estimates.portcostcheck=true; 
         $scope.estimates.ipcostcheck=true;
         $scope.estimates.thccostcheck=true;
         $scope.estimates.thccostcheckap=true;
         $scope.estimates.agentcostcheck=false;
         $scope.estimates.monitoringcostcheck=false;
         $scope.estimates.misccostcheck=true;
         $scope.insuranceCheckAllJv=true;
         $scope.otherAccountCheckAllJv=false;              
         angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {  
			if(!insuranceCost.journalNo)      
             	insuranceCost.otheraccountcheck= true;
         });
         
         angular.forEach($scope.estimates.otherCostList, function(otherCost){       
			if(!otherCost.journalNo)  
            	otherCost.otheraccountcheck=false;
         });
         
         if(vesselOperator=='MARSALINER'){         
           
	        	 if ($scope.estimates.portWiseCharterHireCost && $scope.estimates.portWiseCharterHireCost.length > 0) {
	         	    $scope.estimates.chartercostcheckap = false; 
	         	    $scope.estimates.chartercostcheck = false;
	         	} else if ($scope.estimates.jvNoCH != null && $scope.estimates.jvNoCH != '') {
	         	    $scope.estimates.chartercostcheckap = false; // Uncheck if fully approved
	         	} else {
	         	    $scope.estimates.chartercostcheckap = true;  // Check default if unapproved
	         	}
              $scope.estimates.reeferAllowancecostcheckap=true;
              $scope.estimates.bunkercostcheckap=true;
              $scope.estimates.portcostcheckap=true; 
              $scope.estimates.agentcostcheckap=true;
              $scope.estimates.monitoringcostcheckap=true;
              $scope.estimates.misccostcheckap=true;
              $scope.estimates.misccalcostcheckap=true;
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
              $scope.estimates.lascalcostcheckap=true;
              $scope.estimates.overtimecalcostcheckap=true;
              $scope.estimates.agencycalcostcheckap=true;

              $scope.estimates.portWiseVlsfoCheckAp=true;
              $scope.estimates.portWiseLsmgoCheckAp=true;
              $scope.estimates.portWiseCharterHireCheckAp = false;
              
              $scope.estimates.insuranceCheckAllAp=true;
              $scope.otherAccountCheckAllAp=true;
              $scope.thcCheckAllAp=true;
              $scope.thciraqCheckAllAp=true;
              
			  if(!$scope.estimates.jvNoFO)
              	$scope.estimates.fuelOilCostcheckap=true;

			  if(!$scope.estimates.jvNoGO)
              	$scope.estimates.gasOilCostcheckap=true;
              
			  if(!$scope.estimates.jvNoVLSFO)
             	 $scope.estimates.vlsfoCostcheckap=true;

			  if(!$scope.estimates.jvNoLSMGO)
              	$scope.estimates.lsmgoCostcheckap=true;
              
              angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
				if(!insuranceCost.journalNo)
                  insuranceCost.otheraccountcheckap= true;
                 
              });
              
              angular.forEach($scope.estimates.otherCostList, function(otherCost){
				if(!otherCost.journalNo)
                  otherCost.otheraccountcheckap=true;
                 
              });
             }else{
                 $scope.estimates.agentcostcheckap=true;
                 $scope.estimates.monitoringcostcheckap=true;
                 $scope.estimates.misccostcheckap=true;
                 $scope.estimates.audicalcostcheckap=true;
                 $scope.estimates.misccalcostcheckap=true;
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
                 $scope.estimates.lascalcostcheckap=true;
                 $scope.estimates.overtimecalcostcheckap=true;
                 $scope.estimates.agencycalcostcheckap=true;
                 
                 $scope.estimates.portWiseVlsfoCheckAp=true;
                 $scope.estimates.portWiseLsmgoCheckAp=true;
                 
             }
         angular.forEach($scope.estimates.portCostList, function (portCostObj) {
			if(!portCostObj.journalNo)
             	portCostObj.otheraccountcheckap= $scope.estimates.portcostcheckap;
         });
         angular.forEach($scope.estimates.agencyCostList, function (agencyCostObj) {
			if(!agencyCostObj.journalNo)
             	agencyCostObj.otheraccountcheckap= $scope.estimates.agentcostcheckap;
         });
         angular.forEach($scope.estimates.monitoringCostList, function (agencyMon) {
			if(!agencyMon.journalNo) 
            	 agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap;
         });
         angular.forEach($scope.estimates.miscCostListNew, function (miscCost) {
			if(!miscCost.journalNo)
            	 miscCost.otheraccountcheckap= $scope.estimates.misccostcheckap;
         });
         angular.forEach($scope.estimates.thcCostList, function (thcCostObj) {
			if(!thcCostObj.journalNo)
            	 thcCostObj.otheraccountcheckap= $scope.estimates.thccostcheckap;
         });
         angular.forEach($scope.estimates.termCostList, function(termcostobj){         
			if(!termcostobj.journalNo)
             	termcostobj.otheraccountcheckap=$scope.estimates.termcalcostcheckap;
         });
         
         angular.forEach($scope.estimates.ipastevedoringCostList, function(ipCostObj){         
			if(!ipCostObj.journalNo)
				ipCostObj.otheraccountcheckap=$scope.estimates.thciraqcostcheckap;
         });
         angular.forEach($scope.estimates.tallyCostList, function(tallycostobj){         
			if(!tallycostobj.journalNo)
             	tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
         });
         angular.forEach($scope.estimates.tallyEdiCostList, function(tallyedicostobj){         
			if(!tallyedicostobj.journalNo)
             	tallyedicostobj.otheraccountcheckap=$scope.estimates.tallyedicalcostcheckap;
         });
         // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT) 
         angular.forEach($scope.estimates.ittChargesCostList, function(ittchargescostobj){         
			if(!ittchargescostobj.journalNo)
             	ittchargescostobj.otheraccountcheckap=$scope.estimates.ittchargescalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
         angular.forEach($scope.estimates.lashingUnlashingList, function(lashingUnlashingobj){         
			if(!lashingUnlashingobj.journalNo)
             	lashingUnlashingobj.otheraccountcheckap=$scope.estimates.lashingunlashingcalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
         angular.forEach($scope.estimates.dardanellesList, function(dardanellesobj){         
			if(!dardanellesobj.journalNo)
            	 dardanellesobj.otheraccountcheckap=$scope.estimates.dardanellescalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR PORT CHANGE CHARGES (Port tariff - THLCH _ PCC)
         angular.forEach($scope.estimates.portChangeChargeList, function(portChangeChargeobj){         
			if(!portChangeChargeobj.journalNo)
            	 portChangeChargeobj.otheraccountcheckap=$scope.estimates.portchangechargecalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
         angular.forEach($scope.estimates.stateAgentEmptyMonitoringList, function(stateAgentEmptyMonitoringobj){         
			if(!stateAgentEmptyMonitoringobj.journalNo)
         		stateAgentEmptyMonitoringobj.otheraccountcheckap=$scope.estimates.stateagentemptymonitoringcalcostcheckap;
         });
         // END
         
         //ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
        angular.forEach($scope.estimates.tsCostPrivateVendorList, function(tsCostPrivateVendorobj){ 
			if(!tsCostPrivateVendorobj.journalNo) {        
        		tsCostPrivateVendorobj.otheraccountcheckap=$scope.estimates.tsCostPrivateVendorcalcostcheckap;
			}
        });
        //END T/S COST FOR PRIVATE VENDOR
         
          // ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.freightTaxListChargeList, function(portChangeChargeobj){         
			if(!portChangeChargeobj.journalNo)
            	portChangeChargeobj.otheraccountcheckap=$scope.estimates.freightTaxListChargecheckap;
        });
        // END
        
        // ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)
        angular.forEach($scope.estimates.aqabaPortListChargeList, function(portChangeChargeobj){         
			if(!portChangeChargeobj.journalNo) 
            	portChangeChargeobj.otheraccountcheckap=$scope.estimates.aqabaPortListChargecheckap;
        });
        // END
         // ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
         angular.forEach($scope.estimates.suezCanalTransitChargesList, function(suezCanalTransitChargesObj){         
			if(!suezCanalTransitChargesObj.journalNo)
             	suezCanalTransitChargesObj.otheraccountcheckap=$scope.estimates.suezcanaltransitchargescalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)
         angular.forEach($scope.estimates.reStowCostBudgetedList, function(reStowCostBudgetedObj){         
			if(!reStowCostBudgetedObj.journalNo)
             	reStowCostBudgetedObj.otheraccountcheckap=$scope.estimates.restowcostbudgetedcalcostcheckap;
         });
         // END
         // ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)
         angular.forEach($scope.estimates.ittCostBudgetedList, function(ittCostBudgetedObj){         
			if(!ittCostBudgetedObj.journalNo)
            	 ittCostBudgetedObj.otheraccountcheckap=$scope.estimates.ittcostbudgetedcalcostcheckap;
         });
         // END
         angular.forEach($scope.estimates.lashCostList, function(lashcostobj){         
			if(!lashcostobj.journalNo)
             	lashcostobj.otheraccountcheckap=$scope.estimates.lascalcostcheckap;
         });
         
         angular.forEach($scope.estimates.overtimeCostList, function(overtimecostobj){         
			if(!overtimecostobj.journalNo)
             	overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
         });
         
         
         angular.forEach($scope.estimates.agencycrcCostList, function(agencycrcostobj){         
			if(!agencycrcostobj.journalNo)
             	agencycrcostobj.otheraccountcheckap=$scope.estimates.agencycalcostcheckap;
         });
         
         angular.forEach($scope.estimates.portWiseVlsfoList, function(obj){    
 			if(!obj.journalNo) {     
             	obj.otheraccountcheckap=$scope.estimates.portWiseVlsfoCheckAp;
 			}
         });
         angular.forEach($scope.estimates.portWiseLsmgoList, function(obj){    
 			if(!obj.journalNo) {     
             	obj.otheraccountcheckap=$scope.estimates.portWiseLsmgoCheckAp;
 			}
         });
         angular.forEach($scope.estimates.portWiseCharterHireCost, function(obj){    
             if(!obj.journalNo) {     
                 obj.otheraccountcheckap = $scope.estimates.portWiseCharterHireCheckAp;
             }
         });
         
      // Check if Port Wise data exists. If yes, completely disable the main table's approval flag
         if ($scope.estimates.portWiseCharterHireCost && $scope.estimates.portWiseCharterHireCost.length > 0) {
             $scope.estimates.chartercostcheckap = false; 
             $scope.estimates.chartercostcheck = false;
         } else if ($scope.estimates.jvNoCH != null && $scope.estimates.jvNoCH != '') {
             $scope.estimates.chartercostcheckap = false; // Uncheck if fully approved
         } else {
             $scope.estimates.chartercostcheckap = true;  // Check default if unapproved
         }
         
         var allInsuranceApproved = true;
         var hasInsuranceData = ($scope.estimates.insuranceCostList && $scope.estimates.insuranceCostList.length > 0);
         
         if (hasInsuranceData) {
             angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
                 if (!insuranceCost.journalNo || insuranceCost.journalNo === '') {
                     allInsuranceApproved = false; // Found unapproved data
                 }
             });
         } else {
             allInsuranceApproved = false;
         }
         
         $scope.allInsuranceApprovedFlag = (hasInsuranceData && allInsuranceApproved);

         if ($scope.allInsuranceApprovedFlag) {
             $scope.insuranceCheckAllAp = false;
             $scope.estimates.insuranceCheckAllAp = false;
         } else {
             $scope.insuranceCheckAllAp = true;
             $scope.estimates.insuranceCheckAllAp = true;
         }

         angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
             if (!insuranceCost.journalNo || insuranceCost.journalNo === '') {
                 insuranceCost.otheraccountcheckap = $scope.insuranceCheckAllAp;
             } else {
                 insuranceCost.otheraccountcheckap = false; // Ensure rows with JVPR No are unchecked
             }
         });
         
     }
     
     $scope.bunkercostcheckapCheckAll =function(){
         if ($scope.estimates.bunkercostcheckap) {
             $scope.estimates.bunkercostcheckap = true;
			 
			 if(!$scope.estimates.jvNoFO)
             	$scope.estimates.fuelOilCostcheckap=true;

			 if(!$scope.estimates.jvNoGO)
             	$scope.estimates.gasOilCostcheckap=true;

			 if(!$scope.estimates.jvNoVLSFO)
            	 $scope.estimates.vlsfoCostcheckap=true;

			 if(!$scope.estimates.jvNoLSMGO)
            	 $scope.estimates.lsmgoCostcheckap=true;
         } else {
             $scope.estimates.bunkercostcheckap = false;
			 
			 if(!$scope.estimates.jvNoFO)
            	 $scope.estimates.fuelOilCostcheckap=false;

			 if(!$scope.estimates.jvNoGO)
            	 $scope.estimates.gasOilCostcheckap=false;

			 if(!$scope.estimates.jvNoVLSFO)
            	 $scope.estimates.vlsfoCostcheckap=false;

			 if(!$scope.estimates.jvNoLSMGO)
            	 $scope.estimates.lsmgoCostcheckap=false;
         }
     }
     
     $scope.otherCostApCheckAll =function(){
         if ($scope.otherAccountCheckAllAp) {
             $scope.otherAccountCheckAllAp = true;
         } else {
             $scope.otherAccountCheckAllAp = false;
         }
         angular.forEach($scope.estimates.otherCostList, function (otherCost) {
			if(!otherCost.journalNo)
            	 otherCost.otheraccountcheckap= $scope.otherAccountCheckAllAp;
         });
     }
     
     $scope.portCostApCheckAll =function(){
         if ($scope.estimates.portcostcheckap) {
             $scope.estimates.portcostcheckap = true;
         } else {
             $scope.estimates.portcostcheckap = false;
         }
         angular.forEach($scope.estimates.portCostList, function (portCostObj) {
			if(!portCostObj.journalNo)
             	portCostObj.otheraccountcheckap= $scope.estimates.portcostcheckap;
         });
     }
     
     $scope.agencyCostApCheckAll =function(){
         if ($scope.estimates.agentcostcheckap) {
             $scope.estimates.agentcostcheckap = true;
         } else {
             $scope.estimates.agentcostcheckap = false;
         }
         angular.forEach($scope.estimates.agencyCostList, function (agencyCostObj) {
			if(!agencyCostObj.journalNo)	
             	agencyCostObj.otheraccountcheckap= $scope.estimates.agentcostcheckap;
         });
     }
     
     $scope.monitoringCostApCheckAll =function(){
         if ($scope.estimates.monitoringcostcheckap) {
             $scope.estimates.monitoringcostcheckap = true;
         } else {
             $scope.estimates.monitoringcostcheckap = false;
         }
         angular.forEach($scope.estimates.monitoringCostList, function (agencyMon) {
			if(!agencyMon.journalNo)
            	 agencyMon.otheraccountcheckap= $scope.estimates.monitoringcostcheckap;
         });
     }
     
     $scope.miscCostApCheckAll =function(){
         if ($scope.estimates.misccostcheckap) {
             $scope.estimates.misccostcheckap = true;
         } else {
             $scope.estimates.misccostcheckap = false;
         }
         angular.forEach($scope.estimates.miscCostListNew, function (miscCost) {
			if(!miscCost.journalNo)
             	miscCost.otheraccountcheckap= $scope.estimates.misccostcheckap;
         });
     }
     
     $scope.otherCostJvCheckAll =function(){
         if ($scope.otherAccountCheckAllJv) {
             $scope.otherAccountCheckAllJv = true;
         } else {
             $scope.otherAccountCheckAllJv = false;
         }
         angular.forEach($scope.estimates.otherCostList, function (otherCost) {
			if(!otherCost.journalNo)
             	otherCost.otheraccountcheck= $scope.otherAccountCheckAllJv;
         });
     }
     $scope.insuranceCostApCheckAll =function(){
         if ($scope.insuranceCheckAllAp) {
             $scope.insuranceCheckAllAp = true;
         } else {
             $scope.insuranceCheckAllAp = false;
         }
         angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
			if(!insuranceCost.journalNo)
             	insuranceCost.otheraccountcheckap= $scope.insuranceCheckAllAp;
         });
     }
     $scope.thcCostApCheckAll =function(){
         if ($scope.estimates.thccostcheckap) {
             $scope.thcCheckAllAp = true;
         } else {
             $scope.thcCheckAllAp = false;
         }
         angular.forEach($scope.estimates.thcCostList, function (thcCost) {
			if(!thcCost.journalNo)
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
			if(!ipastevedoringCost.journalNo)
             	ipastevedoringCost.otheraccountcheckap= $scope.estimates.thciraqcostcheckap;
         });
     }
     $scope.insuranceCostJvCheckAll =function(){
         if ($scope.estimates.insuranceCheckAllJv) {
             $scope.insuranceCheckAllJv = true;
         } else {
             $scope.estimates.insuranceCheckAllJv = false;
         }
         angular.forEach($scope.estimates.insuranceCostList, function (insuranceCost) {
			if(!insuranceCost.journalNo)
             	insuranceCost.otheraccountcheck= $scope.estimates.insuranceCheckAllJv;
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
			if(!termcostobj.journalNo)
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
			if(!tallycostobj.journalNo)
            	 tallycostobj.otheraccountcheckap=$scope.estimates.tallycalcostcheckap;
         });
     }
     
  $scope.tallyEdiCostApCheckAll =function(){
         
         if ($scope.estimates.tallyedicalcostcheckap) {
             $scope.estimates.tallyedicalcostcheckap = true;
         } else {
             $scope.estimates.tallyedicalcostcheckap = false;
         }
         angular.forEach($scope.estimates.tallyEdiCostList, function (tallyedicostobj) {
			if(!tallyedicostobj.journalNo)	
            	 tallyedicostobj.otheraccountcheckap=$scope.estimates.tallyedicalcostcheckap;
         });
     }
  
    // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)

    $scope.ittChargesCostApCheckAll =function(){
       if ($scope.estimates.ittchargescalcostcheckap) {
         $scope.estimates.ittchargescalcostcheckap = true;
       } else {
         $scope.estimates.ittchargescalcostcheckap = false;
       }
       angular.forEach($scope.estimates.ittChargesCostList, function (ittchargescostobj) {
		if(!ittchargescostobj.journalNo)
           ittchargescostobj.otheraccountcheckap = $scope.estimates.ittchargescalcostcheckap;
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
		if(!lashingUnlashingobj.journalNo)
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
		if(!dardanellesobj.journalNo)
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
		if(!portchangechargeobj.journalNo)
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
		if(!stateAgentEmptyMonitoringobj.journalNo)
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
		if(!portchangechargeobj.journalNo)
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
		if(!portchangechargeobj.journalNo)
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
		if(!suezcanaltransitchargescostobj.journalNo)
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
		if(!reStowCostBudgetedObj.journalNo)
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
		if(!ittCostBudgetedObj.journalNo)
           ittCostBudgetedObj.otheraccountcheckap = $scope.estimates.ittcostbudgetedcalcostcheckap;
       });
    }

    // END
     
     
     //Lashing
 $scope.lashingCostApCheckAll =function(){
         
         if ($scope.estimates.lascalcostcheckap) {
             $scope.estimates.lascalcostcheckap = true;
         } else {
             $scope.estimates.lashcalcostcheckap = false;
         }
         angular.forEach($scope.estimates.lashCostList, function (lashcostobj) {
			if(!lashcostobj.journalNo) 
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
		if(!overtimecostobj.journalNo)
         overtimecostobj.otheraccountcheckap=$scope.estimates.overtimecalcostcheckap;
     });
 }
 
 $scope.portWiseVlsfoApCheckAll =function(){
	    if ($scope.estimates.portWiseVlsfoCheckAp) {
	      $scope.estimates.portWiseVlsfoCheckAp = true;
	    } else {
	      $scope.estimates.portWiseVlsfoCheckAp = false;
	    }
	    angular.forEach($scope.estimates.portWiseVlsfoList, function (obj) {
			if(!obj.journalNo) {
	        obj.otheraccountcheckap = $scope.estimates.portWiseVlsfoCheckAp;
			  }
	    });
	 }
	
	 $scope.portWiseLsmgoApCheckAll =function(){
	    if ($scope.estimates.portWiseLsmgoCheckAp) {
	      $scope.estimates.portWiseLsmgoCheckAp = true;
	    } else {
	      $scope.estimates.portWiseLsmgoCheckAp = false;
	    }
	    angular.forEach($scope.estimates.portWiseLsmgoList, function (obj) {
			if(!obj.journalNo) {
	        obj.otheraccountcheckap = $scope.estimates.portWiseLsmgoCheckAp;
			  }
	    });
	 }
     
     
     //AGENCY CCRC
     

     $scope.agencycrcCostApCheckAll =function(){
         
         if ($scope.estimates.agencycostcheckap) {
             $scope.estimates.agencycostcheckap = true;
         } else {
             $scope.estimates.agencycostcheckap = false;
         }
         angular.forEach($scope.estimates.agencycrcCostList, function (agencycrccostobj) {
			if(!agencycrccostobj.journalNo)
             agencycrccostobj.otheraccountcheckap=$scope.estimates.agencycostcheckap;
         });
     }
     

     
     
     $scope.jvcostAccountPosting =function(){
        
         
         if(($scope.estimates.chartercostcheck == undefined || $scope.estimates.chartercostcheck ==false) && 
		    ($scope.estimates.reeferAllowancecostcheck == undefined || $scope.estimates.reeferAllowancecostcheck ==false) &&
            ($scope.estimates.bunkercostcheck == undefined || $scope.estimates.bunkercostcheck ==false) &&
            ($scope.estimates.portcostcheck == undefined || $scope.estimates.portcostcheck ==false) &&
            ($scope.estimates.agentcostcheck == undefined || $scope.estimates.agentcostcheck ==false) &&
            ($scope.estimates.monitoringcostcheck == undefined || $scope.estimates.monitoringcostcheck ==false) &&
            ($scope.estimates.misccostcheck == undefined || $scope.estimates.misccostcheck ==false) &&
            ($scope.estimates.misccalcostcheck == undefined || $scope.estimates.misccalcostcheck ==false) &&
            ($scope.estimates.audicalcostcheck == undefined || $scope.estimates.audicalcostcheck ==false) &&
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
            ($scope.estimates.agencycalcostcheck == undefined || $scope.estimates.agencycalcostcheck ==false) &&
            ($scope.estimates.insuranceCheckAllJv == undefined || $scope.estimates.insuranceCheckAllJv ==false) &&
            ($scope.estimates.thccostcheck == undefined || $scope.estimates.thccostcheck ==false) &&
            ($scope.estimates.portWiseCharterHireCheckAp == undefined || $scope.estimates.portWiseCharterHireCheckAp ==false) &&
            ($scope.estimates.ipcostcheck == undefined || $scope.estimates.ipcostcheck ==false)){
             logger.logError("Please select cost to generate JV");
             return  ;
         }
         var totalamount=0;
         
		    // Only add main charter hire cost if Port Wise data DOES NOT exist
		    if($scope.estimates.chartercostcheck==true && (!$scope.estimates.portWiseCharterHireCost || $scope.estimates.portWiseCharterHireCost.length === 0)){
		        totalamount=totalamount+parseFloat($scope.charterHireCost);
		    }  
		    if($scope.estimates.misccalcostcheck==true){
		    	totalamount=totalamount+parseFloat($scope.miscCalCost);
		    } 

			 if($scope.estimates.reeferAllowancecostcheck==true){
			     totalamount=totalamount+parseFloat($scope.reeferAllowanceCost);
			 }  
             if($scope.estimates.audicalcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.audiCalCost);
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
             if($scope.estimates.tsCostPrivateVendorcalcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.tsCostPrivateVendorTotal);
             }
             if($scope.estimates.lascalcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.lashCostTotal);
             }
             if($scope.estimates.overtimecalcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.overtimeCostTotal);
             }
             if($scope.estimates.agencycostcheck==true){
                 totalamount=totalamount+parseFloat($scope.agencyCostTotal);
             }
             
             if($scope.estimates.portWiseVlsfoCheckAp==true){
                 totalamount=totalamount+parseFloat($scope.portWiseVlsfoTotal);
             }
             if($scope.estimates.portWiseLsmgoCheckAp==true){
                 totalamount=totalamount+parseFloat($scope.portWiseLsmgoTotal);
             }
             if($scope.estimates.portWiseCharterHireCheckAp==true){
                 totalamount = totalamount + parseFloat($scope.portWiseCharterHireTotal);
             }
             
             if($scope.estimates.bunkercostcheck==true){
                 totalamount=totalamount+parseFloat($scope.bunkerCostTotal) ;
             }  if($scope.estimates.portcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.portCostTotal) ;
             }  if($scope.estimates.agentcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.agentCostTotal) ;
             }  if($scope.estimates.monitoringcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.monitoringCostTotal) ;    
             } if($scope.estimates.misccostcheck==true){
                 totalamount=totalamount+parseFloat($scope.miscCostTotal) ;    
             } if($scope.estimates.thccostcheck==true){
                 totalamount=totalamount+parseFloat($scope.thcCostTotal) ;
             }
             if($scope.estimates.thccostcheck==true){
                 totalamount=totalamount+parseFloat($scope.thcCostTotal) ;
             }
             
             if($scope.estimates.ipcostcheck==true){
                 totalamount=totalamount+parseFloat($scope.ipCostTotal) ;
             }

             if($scope.insuranceCheckAllJv==true){
                 angular.forEach($scope.estimates.insuranceCostList, function(row, key){
                     
                     if(row.costType!='Charterers Liability Cover'){
                         totalamount=totalamount+parseFloat(row.bcAmount);
                     } 
                      
                 });  
                 
             } 
             angular.forEach($scope.estimates.otherCostList, function(value, key){
                 
                 if(value.otheraccountcheck != undefined && value.otheraccountcheck==true){
                     totalamount=totalamount+parseFloat(value.bcAmount);
                 } 
                  
             });
             if($scope.estimates.vesselOperator != 'MARSALINER'){
                 totalamount=totalamount+parseFloat($scope.estimates.actualRvDays)*200;
             }
                
             totalamount=  totalamount.toFixed(2);
         
         
         $http.post('app/jointvoureport/jvallocation?voyage='+$scope.estimates.voyageId+'&amount='+totalamount+'&jvDate='+$scope.estimates.jvDate).success(function(resultBean) {
             if(resultBean.success==true){
                 logger.logSuccess(resultBean.message);
                 if(resultBean.code!=''){
                     var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
                     var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                     wnd.print();   
                 }
                 $location.path("/controlscreen/estimateList");
                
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
       /*      if(response.success==true){
                 logger.logError(response.message);
             }*/
             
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
     $scope.toggleBlock = function(blockId) {
             $('#'+blockId).slideToggle(10);
     }
     $("div[id$='Block']").slideToggle(10);
     
      /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    // New Logic
    
// PORT-WISE BUNKER POPUP & UTILITY LOGIC
    
    $scope.openPortWiseBunkerPopup = function(bunkerType) {
        $scope.currentBunkerType = bunkerType; 
        
        ngDialog.open({
            scope: $scope,
            template: 'portWiseBunkerPopupTemplate',
            className: 'ngdialog-theme-plain port-wise-bunker-dialog',
            showClose: false, 
            closeByDocument: false,
            closeByEscape: false
        });
    };

    $scope.closeBunkerPopup = function() {
        ngDialog.close();
    };

    $scope.getUniqueValues = function(list, key) {
        if (!list || list.length === 0) return [];
        var values = [];
        angular.forEach(list, function(item) {
            if (item[key] && item[key] !== '' && values.indexOf(item[key]) === -1) {
                values.push(item[key]);
            }
        });
        return values; 
    };
    
    $scope.getSumApproved = function(list) {
        if (!list || list.length === 0) return null; 
        
        var total = 0;
        var hasApproved = false;
        
        angular.forEach(list, function(item) {
            if (item.journalNo && item.journalNo !== '' && item.bcAmountApproved) {
                total += parseFloat(item.bcAmountApproved);
                hasApproved = true;
            }
        });
        
        return hasApproved ? total : null; 
    };
    
    $scope.openPortWiseCharterHirePopup = function() {
        ngDialog.open({
            scope: $scope,
            template: 'portWiseCharterHirePopupTemplate',
            className: 'ngdialog-theme-plain port-wise-bunker-dialog', // Re-using the same CSS class for consistent sizing
            showClose: false, 
            closeByDocument: false,
            closeByEscape: false
        });
    };

    $scope.closeCharterHirePopup = function() {
        ngDialog.close();
    };
     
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