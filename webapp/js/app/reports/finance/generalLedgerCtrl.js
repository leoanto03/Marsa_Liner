'use strict';
app.controller('generalLedgerController', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout,utilsService,$compile) {

    $('#gl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#gl_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    
    $scope.currencyTypeList = [
  	  { id: "USD", text: "USD" },
  	  { id: "TC",  text: "TC" },
  	  { id: "AED", text: "Local (AED)" }
  	];

    $scope.generalLedger = {
            subGroupCode:'',
            groupCode:'',
            companyCode:'',
            fromDate:'',
            toDate:'',
            type:'VSL',
            vesselCode:'',
            voyageCode:'',
            sectorCode:'',
            accountHeadCode:'',
            filterAccountHeadCode:'',
            mainAccountCode:'',
            subAccountCode:'',
            currencyType:'USD',
            objCompanyCodes:[],
            objGroupCodes:[],
            activityCode:'',
            glcheck:false,
            glcheckCuuBased:false,
            glexcheck:false,
            glexacheck:false,
            glexopcheck:false,
            glexldcheck:false,
            glexldcheckCurrBased:false,
            glexopcheckCurrBased:false
    };

    $scope.formreset = function() {
        debugger;
        $scope.generalLedger = {
                subGroupCode:'',
                groupCode:'',
                companyCode:'',
                fromDate:'',
                toDate:'',
                accountHeadCode:'',
                filterAccountHeadCode:'',
                mainAccountCode:'',
                subAccountCode:'',
                objCompanyCodes:[],
                objGroupCodes:[],
                activityCode:''
                
        };
        $scope.cleardata('txtGroupCode');
        
       
        
        $timeout(function() {
           // $("#txtCompanyCode").multiselect("refresh");
            $("#txtCompanyCode").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                  var companyCodes = "", jvpShortNames="";
                  if($scope.generalLedger.objCompanyCodes.length>0){
                      angular.forEach($scope.generalLedger.objCompanyCodes, function (item, key) {
                          debugger;
                          if($scope.generalLedger.objCompanyCodes.length>0){
                              debugger;
                              if($scope.generalLedger.objCompanyCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if(companyCodes==""){
                                      companyCodes = item.id;
                                  }else{
                                      companyCodes +=","+ item.id;
                                  }       
                                  $scope.generalLedger.companyCode = companyCodes;
                              }                             
                          }                              
                      });
                  }else{
                      $scope.generalLedger.companyCode = '';
                  }
                  
                }
              });
            
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            
            }, 2, false);
    };

     $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $scope.vesselList = [];

    $scope.voyageList = [];
    $scope.serviceList = [];
    $scope.vesselactivityList= [];
    $scope.serviceactivityList= [];
    $scope.voyageactivityList= [];
    
    $scope.getDropDownList = function() {
        $http.get('app/trialBalance/getSubGroupList').success(function(data) {
            $scope.subGroupList = data;
        }).error(function(data) {
        });
        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.serviceList = datas;
        }).error(function(datas){
        });
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val())
        .success(function (data) {
            $scope.companyList = data;

            // Pick default company
            var defaultCompany = null;
            var defaultId = null;

            for (var i = 0; i < $scope.companyList.length; i++) {
                if ($scope.companyList[i].baseCompany === 1) {
                    defaultCompany = $scope.companyList[i];
                    defaultId = defaultCompany.id;
                    break;
                }
            }
            if (!defaultCompany && $scope.companyList.length > 0) {
                defaultCompany = $scope.companyList[0];
                defaultId = defaultCompany.id;
            }

            // Wait for Angular to render the ng-options
            $timeout(function () {
                // Destroy any existing multiselect
                try {
                    $("#txtCompanyCode").multiselect('destroy');
                } catch (e) {}

                // Set the native select value BEFORE initializing multiselect
                if (defaultCompany) {
                    // Set the native <select> element's value (must be an array for multiple select)
                    $("#txtCompanyCode").val([defaultId]);
                    
                    // Set the Angular model (array of IDs based on your ng-options)
                    $scope.generalLedger.objCompanyCodes = [defaultId];
                    $scope.generalLedger.companyCode = defaultId;
                    
                    // Trigger digest cycle
                    $scope.$apply();
                }

                // Initialize multiselect
                $("#txtCompanyCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function (option, checked) {
                        $timeout(function() {
                            var selectedValues = $("#txtCompanyCode").val() || [];
                            var cleanValues = selectedValues.map(function(v) {
                                return v.replace('string:', '');
                            });
                            $scope.generalLedger.companyCode = cleanValues.join(",");
                            $scope.generalLedger.objCompanyCodes = cleanValues;
                        });
                    }
                });

                // Rebuild - this will render the multiselect with the pre-selected value
                $("#txtCompanyCode").multiselect('rebuild');

                // Style the button
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                // Debug
                console.log("Default company object:", defaultCompany);
                console.log("Native select value:", $("#txtCompanyCode").val());
                console.log("Angular model:", $scope.generalLedger.objCompanyCodes);
                console.log("Company code string:", $scope.generalLedger.companyCode);

            }, 500); // Increased delay for safety

        })
        .error(function () {
            console.error("Failed to load company list");
        });

        
        $http.get('app/generalLedger/getGroupHeadList').success(function(data) {
            $scope.groupHeadList = data;
            
            $timeout(function() { 
                
                $("#txtGroupCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                      var groupCodes = "";
                      if($scope.generalLedger.objGroupCodes.length>0){
                          angular.forEach($scope.generalLedger.objGroupCodes, function (item, key) {
                              debugger;
                              if($scope.generalLedger.objGroupCodes.length>0){
                                  debugger;
                                  if($scope.generalLedger.objGroupCodes[key]!=undefined){
                                      
                                      var companyCode = item.id;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item.id;
                                      }else{
                                          groupCodes +=","+ item.id;
                                      }       
                                      $scope.generalLedger.groupCode = groupCodes;
                                  }                             
                              }                              
                          });
                      }else{
                          $scope.generalLedger.groupCode = '';
                      }
                      console.log($scope.generalLedger.groupCode);
                    }
                  });
                $("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
        }).error(function(data) {
        });
        
        
        $http.get('app/generalinvoice/getAccountHeadListGL').success(function(datas) {
            $scope.accountHeadList = datas;
            }).error(function(datas) {
        });
    };
    
    $scope.getDropDownList();
    
    $scope.$watch('generalLedger.type',function(newVal,oldVal){
        $scope.generalLedger.vesselCode='';
        $scope.generalLedger.voyageCode='';
        $scope.generalLedger.sectorCode='';
       

    })
    
     $http.get('app/generalLedger/getactivitytype').success(function(datas) {
                    $scope.activitytypelist = datas
                    console.log(datas);
                    }).error(function(datas) {
                }); 
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
    $http.get('app/generalLedger/getVoyageList?activityCode='+newValue).success(function(result) {
        $scope.voyageactivityList = result;
    }).error(function(result) {
    });
    });
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
    $http.get('app/generalLedger/getVesselList?activityCode='+newValue).success(function(result) {
        $scope.vesselactivityList = result;
    }).error(function(result) {
    });
    });
    
    $scope.$watch('generalLedger.activityCode', function(newValue, oldValue) {
        $http.get('app/generalLedger/getSectorList?activityCode='+newValue).success(function(result) {
            $scope.serviceactivityList = result;
        }).error(function(result) {
        });
        });
    
    $scope.$watch('generalLedger.mainAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.subAccountCodeList = [];
            debugger;
            $scope.generalLedger.subGroupCode=newValue.substring(0, 4);
            if(newValue == '10080001'  || newValue == '20020002' || newValue == '20020006' ){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsALL').success(function(datas) {
                    console.log("sub acct 1")
                    $scope.subAccountCodeList = datas
                    console.log(datas);
                    }).error(function(datas) {
                });               
            }else if(newValue == '20010001' || newValue == '10070002' || newValue =='20050015' || newValue=='10120001' || newValue =='20010002' || newValue == '10050002' || newValue == '10050001' || newValue == '10040004'){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditorsALL').success(function(datas) {
                    console.log("sub acct 2")                   
                    $scope.subAccountCodeList = datas;
                  
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    console.log("sub acct 3")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $scope.subAccountCodeList = [];
                $http.get("app/commonUtility/getStaffListForAdvancesALL?companyCode="+$scope.generalLedger.companyCode).success(function(datas) {
                    console.log("sub acct 4")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
            else if(newValue == '10040004' || newValue == '10090017' ){
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getVendorListALL').success(function(datas) {
                    console.log("sub acct 5")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070004' || newValue == '50060004' || newValue == '50000002'){
                
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getVessel').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if( newValue == '20040001'){
                
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeListALL').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas.commonUtilityBean;
                    }).error(function(datas) {
                });   
            }
            /*else{
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.subAccountCodeList = datas.commonUtilityBean;
                    }).error(function(datas) {
                });  
            }*/
        }else{
            $scope.subAccountCodeList = [];
            $http.get('app/commonUtility/getSubAccountCodeListALL').success(function(datas) {
            //    $scope.subAccountCodeList = datas;
                 $scope.subAccountCodeList = datas.commonUtilityBean;
                console.log("sub acct 7")
                console.log(datas);
                }).error(function(datas) {
            });  
        }
    });
    
    $scope.viewGeneralLedgerReport = function(){
    	$scope.generalLedger.glcheck=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
           console.log($scope.generalLedger);
           /*var arr = [], companyCodes = $scope.generalLedger.companyCode.split(",");
           for (var i=0; i<companyCodes.length; i++){
               arr.push(companyCodes[i] ); 
           }             
           console.log(arr);
           $scope.generalLedger.lCompanyCodes=arr;*/
               
           $http.post('app/generalLedger/getGeneralLedgerReport', $scope.generalLedger).success(function(data) {
                if(data.success){
                    debugger;
                    console.log("General Ledger Report");
                    console.log(data);
                    $("#generalLedgerGrid").jqGrid('clearGridData');
                    jQuery('#generalLedgerGrid').jqGrid('clearGridData').jqGrid('setGridParam', {data: data, datatype: 'json'}).trigger('reloadGrid');
                    $scope.populateGeneralLedgerGrid(data);
                    $scope.generalLedger.glcheck=false;
                }else{
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glcheck=false;
           });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glcheck=false;
        }
    };
    
    
    $scope.viewGeneralLedgerReportNew = function(){
    	  if($scope.generalLedger.currencyType == undefined || $scope.generalLedger.currencyType == null || $scope.generalLedger.currencyType==''){
         	 logger.logError("Please Select Currency");
         	 return;
         }
    	$scope.generalLedger.glcheckCuuBased=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
      
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
           console.log($scope.generalLedger);
           /*var arr = [], companyCodes = $scope.generalLedger.companyCode.split(",");
           for (var i=0; i<companyCodes.length; i++){
               arr.push(companyCodes[i] ); 
           }             
           console.log(arr);
           $scope.generalLedger.lCompanyCodes=arr;*/
               
           $http.post('app/generalLedger/getGeneralLedgerReportCurrBased', $scope.generalLedger).success(function(data) {
                if(data.success){
                    debugger;
                    console.log("General Ledger Report");
                    console.log(data);
                    $("#generalLedgerGrid").jqGrid('clearGridData');
                    jQuery('#generalLedgerGrid').jqGrid('clearGridData').jqGrid('setGridParam', {data: data, datatype: 'json'}).trigger('reloadGrid');
                    $scope.populateGeneralLedgerGridNew(data);
                    $scope.generalLedger.glcheckCuuBased=false;
                }else{
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glcheckCuuBased=false;
           });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glcheckCuuBased=false;
        }
    };
    // export excel by account head
    $scope.exportGeneralLedgerExcel = function(){
    	$scope.generalLedger.glexacheck=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcel', $scope.generalLedger).success(function(data) {
            	
            	$scope.exportedFileName = data;
            	
            	if($scope.exportedFileName){
                    debugger;
                    
                    $timeout(function() {
                        $('#GLExport1')[0].click();   // CLEAN click
                    }, 100);
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexacheck=false;
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexacheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexacheck=false;
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glexacheck=false;
        }
        }else{
            if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
                logger.logError("Please select vessel/voyage/service");
            }else{
                $http.post('app/generalLedger/exportGeneralLedgerExcel', $scope.generalLedger).success(function(data) {
                	
                	$scope.exportedFileName = data;
                	
                    if($scope.exportedFileName){
                        debugger;
                        $timeout(function() {
                            $('#GLExport1')[0].click();   // CLEAN click
                        }, 100);
                        logger.logSuccess("Exported successfully!");
                        $scope.generalLedger.glexacheck=false;
                    }else{
                        logger.logError("Failed to export");
                        $scope.generalLedger.glexacheck=false;
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.generalLedger.glexacheck=false;
                });
            } 
        }
    }
    
    $scope.exportGeneralLedgerExcelCurrBased = function(){
        if($scope.generalLedger.currencyType == undefined || $scope.generalLedger.currencyType == null || $scope.generalLedger.currencyType==''){
          	 logger.logError("Please Select Currency");
          	 return;
          }
    	$scope.generalLedger.glexldcheckCurrBased=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        

        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcelCurrBased', $scope.generalLedger).success(function(data) {
            	
            	$scope.exportedFileName = data;
            	
            	if($scope.exportedFileName){
                    debugger;
                    
                    $timeout(function() {
                        $('#GLExport1')[0].click();   // CLEAN click
                    }, 100);
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexldcheckCurrBased=false;
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexldcheckCurrBased=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexldcheckCurrBased=false;
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glexldcheckCurrBased=false;
        }
        }else{
            if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
                logger.logError("Please select vessel/voyage/service");
            }else{
                $http.post('app/generalLedger/exportGeneralLedgerExcelCurrBased', $scope.generalLedger).success(function(data) {
                	
                	$scope.exportedFileName = data;
                	
                    if($scope.exportedFileName){
                        debugger;
                        $timeout(function() {
                            $('#GLExport1')[0].click();   // CLEAN click
                        }, 100);
                        logger.logSuccess("Exported successfully!");
                        $scope.generalLedger.glexldcheckCurrBased=false;
                    }else{
                        logger.logError("Failed to export");
                        $scope.generalLedger.glexldcheckCurrBased=false;
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.generalLedger.glexldcheckCurrBased=false;
                });
            } 
        }
    }
    //export excel
    $scope.exportGeneralLedgerExcelOP = function(){
        if($scope.isRelatedParty)
            $scope.exportGeneralLedgerExcelRP();
            else
                $scope.exportGeneralLedgerExcelnormal();
    }
    
    $scope.exportGeneralLedgerExcelnormal  = function(){
    	  $scope.generalLedger.glexcheck=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        console.log($scope.generalLedger);
      if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcelOP', $scope.generalLedger).success(function(data) {
                
            	$scope.exportedFileName = data.filename;
            	
            	if($scope.exportedFileName && $scope.exportedFileName !== ""){
                    debugger;
                /*    $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');*/
//                    $scope.filePath = "filePath/" + data.filename;
//                    $scope.fileName = data.filename;
                    $timeout(function() {
                        $('#GLExport').simulateClick('click')
                    }, 100);
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexcheck=false;
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexcheck=false;
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glexcheck=false;
          
                
        }
        
    }else{
     if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
        logger.logError("Please select vessel/voyage/service");
    }else{
        $http.post('app/generalLedger/exportGeneralLedgerExcelOP', $scope.generalLedger).success(function(data) {
            if(data){
                debugger;
            /*    $("#GLExport").bind('click', function() {
                });
                $('#GLExport').simulateClick('click');*/
                $scope.filePath = "filePath/" + data.filename;
                $scope.fileName = data.filename;
                $timeout(function() {
                    $('#GLExport').simulateClick('click')
                }, 100);
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }
    }
    
    }
    
    $scope.exportGeneralLedgerExcelCurrBasedOp  = function(){
   	 if($scope.generalLedger.currencyType == undefined || $scope.generalLedger.currencyType == null || $scope.generalLedger.currencyType==''){
    	 logger.logError("Please Select Currency");
    	 return;
    }
    	  $scope.generalLedger.glexopcheckCurrBased=true;

  	  
      debugger;
      $scope.generalLedger.fromDate = $('#fromDate').val();
      $scope.generalLedger.toDate = $('#toDate').val();
      
      if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
          $scope.generalLedger.fromDate='01/01/2017';
      }
      if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
          var d = new Date();
          var mon=Number(d.getMonth())+1;
          var day=d.getDate();
          var yr=d.getFullYear();
          $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
      }
      console.log($scope.generalLedger);
    if($scope.generalLedger.activityCode==''){
      if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
          $http.post('app/generalLedger/exportGeneralLedgerExcelOPCurrBased', $scope.generalLedger).success(function(data) {
              
          	$scope.exportedFileName = data.filename;
          	
          	if($scope.exportedFileName && $scope.exportedFileName !== ""){
                  debugger;
              /*    $("#GLExport").bind('click', function() {
                  });
                  $('#GLExport').simulateClick('click');*/
//                  $scope.filePath = "filePath/" + data.filename;
//                  $scope.fileName = data.filename;
                  $timeout(function() {
                      $('#GLExport').simulateClick('click')
                  }, 100);
                  logger.logSuccess("Exported successfully!");
                  $scope.generalLedger.glexopcheckCurrBased=false;
              }else{
                  logger.logError("Failed to export");
                  $scope.generalLedger.glexopcheckCurrBased=false;
              }
              
          }).error(function(data) {
              logger.logError("Error Please Try Again");
              $scope.generalLedger.glexopcheckCurrBased=false;
          });
      }else{
          if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
              logger.logError("Please select Company and valid date range");
          else if($scope.generalLedger.companyCode =='')
              logger.logError("Please select Company");
          else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
              logger.logError("Please select valid date range");
          $scope.generalLedger.glexopcheckCurrBased=false;
        
              
      }
      
  }else{
   if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
      logger.logError("Please select vessel/voyage/service");
  }else{
      $http.post('app/generalLedger/exportGeneralLedgerExcelOP', $scope.generalLedger).success(function(data) {
          if(data){
              debugger;
          /*    $("#GLExport").bind('click', function() {
              });
              $('#GLExport').simulateClick('click');*/
              $scope.filePath = "filePath/" + data.filename;
              $scope.fileName = data.filename;
              $timeout(function() {
                  $('#GLExport').simulateClick('click')
              }, 100);
              logger.logSuccess("Exported successfully!");
          }else{
              logger.logError("Failed to export");
          }
          
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
      
      }
  }
  
  }
    
    $scope.exportGeneralLedgerExcelRP  = function(){
    	$scope.generalLedger.glexcheck=true;
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        console.log($scope.generalLedger);
      if($scope.generalLedger.activityCode==''){
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportGeneralLedgerExcelRP', $scope.generalLedger).success(function(data) {
                if(data){
                    debugger;
                   /* $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');*/
                    $scope.filePath = "filePath/" + data.filename;
                    $scope.fileName = data.filename;
                    $timeout(function() {
                        $('#GLExport').simulateClick('click')
                    }, 100);
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexcheck=false;
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexcheck=false;
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glexcheck=false;
           
          
                
        }
        
    }else{
     if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
        logger.logError("Please select vessel/voyage/service");
    }else{
        $http.post('app/generalLedger/exportGeneralLedgerExcelRP', $scope.generalLedger).success(function(data) {
            if(data){
                debugger;
                $("#GLExport").bind('click', function() {
                });
                $('#GLExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
                $scope.generalLedger.glexcheck=false;
            }else{
                logger.logError("Failed to export");
                $scope.generalLedger.glexcheck=false;
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.generalLedger.glexcheck=false;
        });
        
        }
    }
    
    }
    
    
    $scope.printLedger = function(){
        debugger;
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        $scope.generalLedger.accountHeadCode =$scope.generalLedger.mainAccountCode;
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        if($scope.generalLedger.fromDate!="" && $scope.generalLedger.toDate!=""){
            $http.post('app/generalLedger/printGLReport', $scope.generalLedger).success(function(data) {

                var mywindow = window.open('', 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                mywindow.document.write(data);
                mywindow.document.close(); // necessary for IE >= 10
                mywindow.focus(); // necessary for IE >= 10
                mywindow.print();
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please Select Date Range");
        }
        }
    
    
    
    
    $scope.exportTransactionLevelExcel = function(){
        debugger;
        $scope.generalLedger.glexopcheck=true
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/exportTransactionLevelExcel', $scope.generalLedger).success(function(data) {
            	$scope.exportedTxnFileName = data;

            	if($scope.exportedTxnFileName){	
                    debugger;
                    $timeout(function() {
                        $('#GLExport2')[0].click();   // CLEAN click
                    }, 100);
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexopcheck=false
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexopcheck=false
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexopcheck=false
            });
        }else{
            if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.generalLedger.glexopcheck=false
        }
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
    
    $scope.populateGeneralLedgerGridNew = function (sgListData) {

        var currencyType = $scope.generalLedger.currencyType; // USD / TC / AED

        // -------------------- COMMON FUNCTION --------------------
        function getCurrencyColumns(currencyType) {

            function moneyCol(field, label) {
                return {
                    name: field,
                    index: field,
                    width: 130,
                    align: "right",
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                };
            }

            var colNames = [];
            var colModel = [];

            if (currencyType === "USD") {
                colNames = [
                    "Opening Bal Debit USD", "Opening Bal Credit USD", "Opening Bal USD",
                    "Debit USD", "Credit USD",
                    "Closing Bal Debit USD", "Closing Bal Credit USD", "Closing Bal USD"
                ];
                colModel = [
                    moneyCol("usdOpeningBalDebit"),
                    moneyCol("usdOpeningBalCredit"),
                    moneyCol("usdOpeningBal"),
                    moneyCol("usdDebit"),
                    moneyCol("usdCredit"),
                    moneyCol("usdClosingBalDebit"),
                    moneyCol("usdClosingBalCredit"),
                    moneyCol("usdClosingBal")
                ];
            }
            else if (currencyType === "TC") {
                colNames = [
                    "Opening Bal Debit TC", "Opening Bal Credit TC", "Opening Bal TC",
                    "Debit TC", "Credit TC",
                    "Closing Bal Debit TC", "Closing Bal Credit TC", "Closing Bal TC"
                ];
                colModel = [
                    moneyCol("tcOpeningBalDebit"),
                    moneyCol("tcOpeningBalCredit"),
                    moneyCol("tcOpeningBal"),
                    moneyCol("tcDebit"),
                    moneyCol("tcCredit"),
                    moneyCol("tcClosingBalDebit"),
                    moneyCol("tcClosingBalCredit"),
                    moneyCol("tcClosingBal")
                ];
            }
            else if (currencyType === "AED") {
                colNames = [
                    "Opening Bal Debit AED", "Opening Bal Credit AED", "Opening Bal AED",
                    "Debit AED", "Credit AED",
                    "Closing Bal Debit AED", "Closing Bal Credit AED", "Closing Bal AED"
                ];
                colModel = [
                    moneyCol("aedOpeningBalDebit"),
                    moneyCol("aedOpeningBalCredit"),
                    moneyCol("aedopeningbalance"),
                    moneyCol("aeddebit"),
                    moneyCol("aedcredit"),
                    moneyCol("aedClosingBalDebit"),
                    moneyCol("aedClosingBalCredit"),
                    moneyCol("aedclosingbalance")
                ];
            }

            return { colNames: colNames, colModel: colModel };
        }

        // -------------------- LAYER 3 DYNAMIC FUNCTION --------------------
        function getLayer3CurrencyCols(currencyType) {

            function moneyCol(field, label) {
                return {
                    name: field,
                    index: field,
                    width: 140,
                    align: "right",
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                };
            }

            if (currencyType === "USD") {
                return {
                    colNames: ["Debit USD", "Credit USD"],
                    colModel: [
                        moneyCol("bcDebit", "Debit USD"),
                        moneyCol("bcCredit", "Credit USD")
                    ]
                };
            }
            else if (currencyType === "TC") {
                return {
                    colNames: ["Debit TC", "Credit TC"],
                    colModel: [
                        moneyCol("tcDebit", "Debit TC"),
                        moneyCol("tcCredit", "Credit TC")
                    ]
                };
            }
            else if (currencyType === "AED") {
                return {
                    colNames: ["Debit AED", "Credit AED"],
                    colModel: [
                        moneyCol("aeddebit", "Debit AED"),
                        moneyCol("aedcredit", "Credit AED")
                    ]
                };
            }

            return { colNames: [], colModel: [] };
        }

        // -------------------- LAYER 1 COLS --------------------
        var currencyCols = getCurrencyColumns(currencyType);

        var layer1ColNames = ['Sub Group Head Code', 'Sub Group Head Name'].concat(currencyCols.colNames);

        var layer1ColModel = [
            { name: 'subGroupCode', index: 'subGroupCode', width: 120, align: "left" },
            { name: 'subGroupName', index: 'subGroupName', width: 250, align: "left" }
        ].concat(currencyCols.colModel);

        $("#generalLedgerGrid").GridUnload();

        $("#generalLedgerGrid").jqGrid({
            data: sgListData.lGeneralLedgerList,
            datatype: "local",
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            loadonce: true,
            gridview: true,

            colNames: layer1ColNames,
            colModel: layer1ColModel,

            pager: "#generalLedgerPage",
            viewrecords: true,
            ignoreCase: true,

            subGrid: true,
            subGridOptions: {
                "plusicon": 'ui-icon-plus',
                "minusicon": 'ui-icon-minus'
            },

            footerrow: true,

            // -------------------- LAYER 1 FOOTER --------------------
            loadComplete: function () {

                var $grid = $('#generalLedgerGrid');

                function sum(field) {
                    return $grid.jqGrid('getCol', field, false, 'sum') || 0;
                }

                var footerObj = { subGroupName: "Total" };

                if (currencyType === "USD") {
                    footerObj.usdOpeningBalDebit = sum("usdOpeningBalDebit").toFixed(2);
                    footerObj.usdOpeningBalCredit = sum("usdOpeningBalCredit").toFixed(2);
                    footerObj.usdOpeningBal = sum("usdOpeningBal").toFixed(2);
                    footerObj.usdDebit = sum("usdDebit").toFixed(2);
                    footerObj.usdCredit = sum("usdCredit").toFixed(2);
                    footerObj.usdClosingBalDebit = sum("usdClosingBalDebit").toFixed(2);
                    footerObj.usdClosingBalCredit = sum("usdClosingBalCredit").toFixed(2);
                    footerObj.usdClosingBal = sum("usdClosingBal").toFixed(2);
                }
                else if (currencyType === "TC") {
                    footerObj.tcOpeningBalDebit = sum("tcOpeningBalDebit").toFixed(2);
                    footerObj.tcOpeningBalCredit = sum("tcOpeningBalCredit").toFixed(2);
                    footerObj.tcOpeningBal = sum("tcOpeningBal").toFixed(2);
                    footerObj.tcDebit = sum("tcDebit").toFixed(2);
                    footerObj.tcCredit = sum("tcCredit").toFixed(2);
                    footerObj.tcClosingBalDebit = sum("tcClosingBalDebit").toFixed(2);
                    footerObj.tcClosingBalCredit = sum("tcClosingBalCredit").toFixed(2);
                    footerObj.tcClosingBal = sum("tcClosingBal").toFixed(2);
                }
                else if (currencyType === "AED") {
                    footerObj.aedOpeningBalDebit = sum("aedOpeningBalDebit").toFixed(2);
                    footerObj.aedOpeningBalCredit = sum("aedOpeningBalCredit").toFixed(2);
                    footerObj.aedopeningbalance = sum("aedopeningbalance").toFixed(2);
                    footerObj.aeddebit = sum("aeddebit").toFixed(2);
                    footerObj.aedcredit = sum("aedcredit").toFixed(2);
                    footerObj.aedClosingBalDebit = sum("aedClosingBalDebit").toFixed(2);
                    footerObj.aedClosingBalCredit = sum("aedClosingBalCredit").toFixed(2);
                    footerObj.aedclosingbalance = sum("aedclosingbalance").toFixed(2);
                }

                $(this).jqGrid('footerData', 'set', footerObj);
            },

            // -------------------- LAYER 2 --------------------
            subGridRowExpanded: function (subgrid_id, row_id) {

                var subgrid_table_id = subgrid_id + "_t";
                var pager_id = "p_" + subgrid_table_id;

                var rowData = jQuery('#generalLedgerGrid').jqGrid('getRowData', row_id);
                $scope.generalLedger.subGroupCode = rowData.subGroupCode;

                $("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table><div id='" + pager_id + "' class='scroll'></div>");

                $http.post('app/generalLedger/getGeneralLedgerAHLevelCurrBased', $scope.generalLedger).success(function (data) {

                    if (data.success) {

                        var glAHlevelDataList = data.lGeneralLedgerAHList;

                        // LAYER 2 COLUMNS
                        var currencyCols2 = getCurrencyColumns(currencyType);

                        var layer2ColNames = ['Acct Head Code', 'Acct Head Name'].concat(currencyCols2.colNames);

                        var layer2ColModel = [
                            { name: 'accountHeadCode', index: 'accountHeadCode', width: 200, align: "left" },
                            { name: 'accountHeadName', index: 'accountHeadName', width: 250, align: "left" }
                        ].concat(currencyCols2.colModel);

                        $("#" + subgrid_table_id).jqGrid({
                            datatype: "local",
                            data: glAHlevelDataList,

                            colNames: layer2ColNames,
                            colModel: layer2ColModel,

                            autowidth: true,
                            height: '100%',
                            pager: pager_id,
                            sortname: 'num',
                            sortorder: "asc",

                            subGrid: true,
                            subGridOptions: {
                                "plusicon": 'ui-icon-plus',
                                "minusicon": 'ui-icon-minus'
                            },

                            footerrow: true,

                            // -------------------- LAYER 2 FOOTER --------------------
                            loadComplete: function () {

                                var $grid2 = $("#" + subgrid_table_id);

                                function sum2(field) {
                                    return $grid2.jqGrid('getCol', field, false, 'sum') || 0;
                                }

                                var footerObj2 = { accountHeadName: "Total" };

                                if (currencyType === "USD") {
                                    footerObj2.usdOpeningBalDebit = sum2("usdOpeningBalDebit").toFixed(2);
                                    footerObj2.usdOpeningBalCredit = sum2("usdOpeningBalCredit").toFixed(2);
                                    footerObj2.usdOpeningBal = sum2("usdOpeningBal").toFixed(2);
                                    footerObj2.usdDebit = sum2("usdDebit").toFixed(2);
                                    footerObj2.usdCredit = sum2("usdCredit").toFixed(2);
                                    footerObj2.usdClosingBalDebit = sum2("usdClosingBalDebit").toFixed(2);
                                    footerObj2.usdClosingBalCredit = sum2("usdClosingBalCredit").toFixed(2);
                                    footerObj2.usdClosingBal = sum2("usdClosingBal").toFixed(2);
                                }
                                else if (currencyType === "TC") {
                                    footerObj2.tcOpeningBalDebit = sum2("tcOpeningBalDebit").toFixed(2);
                                    footerObj2.tcOpeningBalCredit = sum2("tcOpeningBalCredit").toFixed(2);
                                    footerObj2.tcOpeningBal = sum2("tcOpeningBal").toFixed(2);
                                    footerObj2.tcDebit = sum2("tcDebit").toFixed(2);
                                    footerObj2.tcCredit = sum2("tcCredit").toFixed(2);
                                    footerObj2.tcClosingBalDebit = sum2("tcClosingBalDebit").toFixed(2);
                                    footerObj2.tcClosingBalCredit = sum2("tcClosingBalCredit").toFixed(2);
                                    footerObj2.tcClosingBal = sum2("tcClosingBal").toFixed(2);
                                }
                                else if (currencyType === "AED") {
                                    footerObj2.aedOpeningBalDebit = sum2("aedOpeningBalDebit").toFixed(2);
                                    footerObj2.aedOpeningBalCredit = sum2("aedOpeningBalCredit").toFixed(2);
                                    footerObj2.aedopeningbalance = sum2("aedopeningbalance").toFixed(2);
                                    footerObj2.aeddebit = sum2("aeddebit").toFixed(2);
                                    footerObj2.aedcredit = sum2("aedcredit").toFixed(2);
                                    footerObj2.aedClosingBalDebit = sum2("aedClosingBalDebit").toFixed(2);
                                    footerObj2.aedClosingBalCredit = sum2("aedClosingBalCredit").toFixed(2);
                                    footerObj2.aedclosingbalance = sum2("aedclosingbalance").toFixed(2);
                                }

                                $(this).jqGrid('footerData', 'set', footerObj2);
                            },

                            // -------------------- LAYER 3 --------------------
                            subGridRowExpanded: function (subgrid_child_id, row_id) {

                                var subgridchild_table_id = subgrid_child_id + "_t";
                                var pager_id3 = "p_" + subgridchild_table_id;

                                var rowData2 = jQuery('#' + subgrid_table_id).jqGrid('getRowData', row_id);
                                $scope.generalLedger.accountHeadCode = rowData2.accountHeadCode;

                                $("#" + subgrid_child_id).html("<table id='" + subgridchild_table_id + "' class='scroll'></table><div id='" + pager_id3 + "' class='scroll'></div>");

                                $http.post('app/generalLedger/getGLTransactionLevelCurrBased', $scope.generalLedger).success(function (data) {

                                    if (data.success) {

                                        var glTransactionlevelDataList = data.lGeneralLedgerTransactionList;

                                        // LAYER 3 CURRENCY BASED COLS
                                        var layer3CurrCols = getLayer3CurrencyCols(currencyType);

                                        var layer3ColNames = [
                                            'Transaction No', 'Intra Company Voucher No', 'Ledger Dt',
                                            'Party Inv No', 'Narration',
                                            'SA Code', 'SA Name',
                                            'Currency', 'Ex-Rate'
                                        ].concat(layer3CurrCols.colNames).concat([
                                            'Status', 'Allocated to'
                                        ]);

                                        var layer3ColModel = [
                                            { name: 'transactionNo', index: 'transactionNo', width: 120, align: "left", classes: 'cursor-pointer' },
                                            { name: 'voucherNo', index: 'voucherNo', width: 120, align: "left" },
                                            { name: 'ledgerDate', index: 'ledgerDate', width: 100, align: "left" },
                                            { name: 'partyInvoiceNo', index: 'partyInvoiceNo', width: 120, align: "left" },
                                            { name: 'narration', index: 'narration', width: 250, align: "left" },
                                            { name: 'subAccountCode', index: 'subAccountCode', width: 90, align: "left" },
                                            { name: 'subAccountName', index: 'subAccountName', width: 250, align: "left" },
                                            { name: 'currency', index: 'currency', width: 70, align: "left" },
                                            { name: 'exchangeRate', index: 'exchangeRate', width: 80, align: "right" }
                                        ].concat(layer3CurrCols.colModel).concat([
                                            { name: 'allocationStatus', index: 'allocationStatus', width: 100, align: "left" },
                                            { name: 'allocatedTo', index: 'allocatedTo', width: 100, align: "left" }
                                        ]);

                                        $("#" + subgridchild_table_id).jqGrid({
                                            datatype: "local",
                                            data: glTransactionlevelDataList,
                                            colNames: layer3ColNames,
                                            colModel: layer3ColModel,

                                            onCellSelect: function (rowid, iCol) {
                                                var cm = jQuery("#" + subgridchild_table_id).jqGrid("getGridParam", "colModel");
                                                var transactionNoCell = jQuery("#" + subgridchild_table_id).jqGrid("getCell", rowid, "transactionNo");
                                                var colName = cm[iCol];

                                                if (colName.name == "transactionNo") {
                                                    utilsService.reportVoucherPrint(transactionNoCell);
                                                }
                                            },

                                            autowidth: true,
                                            height: '100%',
                                            pager: pager_id3,
                                            sortname: 'num',
                                            sortorder: "asc"
                                        }).jqGrid('setGridParam', { data: glTransactionlevelDataList }).trigger("reloadGrid");
                                    }

                                }).error(function () { });
                            }

                        }).jqGrid('setGridParam', { data: glAHlevelDataList }).trigger("reloadGrid");
                    }

                }).error(function () { });
            }

        }).jqGrid('setGridParam', { data: sgListData.lGeneralLedgerList }).trigger("reloadGrid");
    };

    
    $scope.populateGeneralLedgerGrid = function(sgListData){
        var companyCode = $("#companyCode").val();
//        alert(companyCode);
        if(companyCode=='C0029' || companyCode=='C0033'){
            $scope.currencCode= "(MYR)";
        }else{
            $scope.currencCode= "";
        }
        console.log("sgListData")
        console.log(sgListData)
        debugger;
        var data=[];
        $("#generalLedgerGrid").GridUnload();
        $("#generalLedgerGrid").jqGrid({
            data: sgListData.lGeneralLedgerList,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Sub Group Head Code', 'Sub Group Head Name','Opening Bal USD','Debit-USD', 'Credit-USD','Closing Bal USD','TC Opening','TC Debit', 'TC Credit','TC Closing'],
            colModel:[
                {name:'subGroupCode',index:'subGroupCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'subGroupName',index:'subGroupName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'openingBalance',index:'openingBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'bcDebit',index:'bcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'bcCredit',index:'bcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'currentBalance',index:'currentBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'openingBalanceTC',index:'openingBalanceTC', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'tcDebit',index:'tcDebit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'tcCredit',index:'tcCredit', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'currentTCBalance',index:'currentTCBalance', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
                ],
            pager: "#generalLedgerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            footerrow: true,
            loadComplete: function () {
                var $grid = $('#generalLedgerGrid');
                var tcCredit = $grid.jqGrid('getCol', 'tcCredit', false, 'sum');
                var tcDebit = $grid.jqGrid('getCol', 'tcDebit', false, 'sum');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var closingbal = $grid.jqGrid('getCol', 'currentBalance', false, 'sum');
                var closingbalTC = $grid.jqGrid('getCol', 'currentTCBalance', false, 'sum');
                var openingbal = $grid.jqGrid('getCol', 'openingBalance', false, 'sum');
                var openingbalTC = $grid.jqGrid('getCol', 'openingBalanceTC', false, 'sum');


                
                var difference = debit - credit;
                var tcDifference = tcDebit - tcCredit;
                
                console.log("difference")
                 console.log(sgListData.amt.closingBalance)


                 $(this).jqGrid('footerData','set',{ subGroupName:'Total', openingBalance:openingbal.toFixed(2),openingBalanceTC:openingbalTC.toFixed(2),tcDebit:tcDebit.toFixed(2),tcCredit:tcCredit.toFixed(2),
                     bcDebit:debit.toFixed(2),bcCredit:credit.toFixed(2),currentTCBalance:closingbalTC.toFixed(2),currentBalance:closingbal.toFixed(2)});
             },
            
           
            
            
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#generalLedgerGrid').jqGrid ('getRowData', row_id);
                $scope.generalLedger.subGroupCode =rowData.subGroupCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/generalLedger/getGeneralLedgerAHLevel',$scope.generalLedger).success(function(data) {
                 if(data.success){
                     debugger;
                     var glAHlevelDataList =data.lGeneralLedgerAHList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: glAHlevelDataList,
                     colNames:['Acct Head Code','Acct Head Name','Opening Bal USD','Debit-USD', 'Credit-USD','Closing Bal USD','TC Opening','TC Debit', 'TC Credit','TC Closing'],
                     
                     colModel:[
                            {name:'accountHeadCode',index:'accountHeadCode', width:200, align:"left",searchoptions:{sopt:['cn']}},
                            {name:'accountHeadName',index:'accountHeadName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'openingBalance',index:'openingBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'bcDebit',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'bcCredit',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'currentBalance',index:'currentBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'openingBalanceTC',index:'openingBalanceTC', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'tcDebit',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'tcCredit',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'currentTCBalance',index:'currentTCBalance', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }}
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: true,
                     subGridOptions: {
                         "plusicon" : 'ui-icon-plus',
                         "minusicon" : 'ui-icon-minus'
                     },
                     

                     footerrow: true,

                     subGridRowExpanded: function(subgrid_child_id, row_id) {
                         debugger;
                         var subgridchild_table_id, pager_id; subgridchild_table_id = subgrid_child_id+"_t";
                         pager_id = "p_"+subgridchild_table_id;
                         var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', row_id);
                         $scope.generalLedger.accountHeadCode =rowData.accountHeadCode;
                         $("#"+subgrid_child_id).html("<table id='"+subgridchild_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                         $http.post('app/generalLedger/getGLTransactionLevel', $scope.generalLedger).success(function(data) {
                          if(data.success){
                              debugger;
                              var glTransactionlevelDataList =data.lGeneralLedgerTransactionList;
                              $("#"+subgridchild_table_id).jqGrid({
                              datatype: "local",
                              data: glTransactionlevelDataList,
                              colNames:['Transaction No','Intra Company Voucher No','Ledger Dt','Party Inv No','Narration','SA Code','SA Name','Currency','Ex-Rate','BC Debit','BC Credit','TC Debit','TC Credit','Status','Allocated to'],
                              colModel:[
                                 {name:'transactionNo',index:'transactionNo', width:100, align:"left",
                                     searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                                 {name:'voucherNo',index:'voucherNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},    
                                 {name:'ledgerDate',index:'ledgerDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'partyInvoiceNo',index:'partyInvoiceNo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'narration',index:'narration', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'subAccountCode',index:'subAccountCode', width:70, align:"left",searchoptions:{sopt:['cn']}},
                                 {name:'subAccountName',index:'subAccountName', width:300, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'currency',index:'currency', width:50,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'exchangeRate',index:'exchangeRate', width:50,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'bcDebit',index:'bcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                 {name:'bcCredit',index:'bcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                 {name:'tcDebit',index:'tcDebit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                 {name:'tcCredit',index:'tcCredit', width:150,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                                 {name:'allocationStatus',index:'allocationStatus', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 {name:'allocatedTo',index:'allocatedTo', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                 ],
                                 onCellSelect: function(rowid, iCol)
                                 {
                                     debugger;
                                     /* Row Click Based Event ******************** Start */
                                     var cm = jQuery("#"+subgridchild_table_id).jqGrid("getGridParam", "colModel");
                                     var transactionNoCell = jQuery("#"+subgridchild_table_id).jqGrid("getCell", rowid, "transactionNo");
                                     var colName = cm[iCol];
                                     console.log(colName);
                                     if(colName.name=="transactionNo"){
                                         utilsService.reportVoucherPrint(transactionNoCell);
                                     }
                                     //jqGridRowClickBasedEvent('productMasterGrid',rowid,'viewRow','editrow',iCol,colName.name);
                                     /* Row Click Based Event ******************** Endss */ 
                                 },
                              autowidth: true,
                              height: '100%',
                              pager: pager_id,
                              sortname: 'num',
                              sortorder: "asc", }).jqGrid('setGridParam', { data : glTransactionlevelDataList }).trigger("reloadGrid");
                          }
                         
                         }).error(function(tbAHlevelDataList) {
                         });
                      } }).jqGrid('setGridParam', { data : glAHlevelDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(glAHlevelDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : sgListData }).trigger("reloadGrid");
        
    }
    
    
    // GL ledger seq based excel start //
    
    $scope.generateLedgerSeqExcel = function(){
    	$scope.generalLedger.glexldcheck=true;
      debugger;
        $scope.generalLedger.ledgerNo = $('#ledgerNo').val();
        $scope.generalLedger.fromDate = $('#fromDate').val();
        $scope.generalLedger.toDate = $('#toDate').val();
        
        if(($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') &&  $scope.generalLedger.fromDate==''){
            $scope.generalLedger.fromDate='01/01/2017';
        }
        if( ($scope.generalLedger.vesselCode !='' ||  $scope.generalLedger.vesselCode !='' || $scope.generalLedger.vesselCode !='') && $scope.generalLedger.toDate==''){
            var d = new Date();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            $scope.generalLedger.toDate=day+"/"+mon+"/"+yr;
        }
        $scope.generalLedger.glcheck=true;
        if($scope.generalLedger.activityCode==''){
        	$scope.generalLedger.glcheck=true;
        if($scope.generalLedger.toDate !='' && $scope.generalLedger.fromDate != '' && $scope.generalLedger.companyCode !=''){
            $http.post('app/generalLedger/generateLedgerSeqExcel', $scope.generalLedger).success(function(data) {
                
            	$scope.exportedFileName = data;
            	
            	if($scope.exportedFileName){
                    debugger;
                    
                    $timeout(function() {
                        $('#GLExport3')[0].click();   // CLEAN click
                    }, 100);
                   
                    logger.logSuccess("Exported successfully!");
                    $scope.generalLedger.glexldcheck=false;
                  
                }else{
                    logger.logError("Failed to export");
                    $scope.generalLedger.glexldcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.generalLedger.glexldcheck=false;
            });
        }else{
             if($scope.generalLedger.ledgerNo =='' || $scope.generalLedger.ledgerNo == undefined) 
                logger.logError("Please enter GL ledger Seq No");
            else if(($scope.generalLedger.toDate =='' || $scope.generalLedger.fromDate == '') && $scope.generalLedger.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.generalLedger.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.generalLedger.toDate =='' && $scope.generalLedger.fromDate == '')
                logger.logError("Please select valid date range");
            else 
                logger.logError("unable to download the GL Ledger Seq report");
             $scope.generalLedger.glexldcheck=false;
        
        }
        }else{
            if($scope.generalLedger.vesselCode==''&&$scope.generalLedger.voyageCode==''&&$scope.generalLedger.sectorCode==''){
                logger.logError("Please select vessel/voyage/service");
            }else{
            	$scope.generalLedger.glexldcheck=true;
                $http.post('app/generalLedger/generateLedgerSeqExcel', $scope.generalLedger).success(function(data) {
                    if(data){
                        debugger;
                        $("#GLSeqExport").bind('click', function() {
                        });
                        $('#GLSeqExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                        $scope.generalLedger.glexldcheck=false;
                    }else{
                        logger.logError("Failed to export");
                        $scope.generalLedger.glexldcheck=false;
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.generalLedger.glexldcheck=false;
                });
               
            }
            
        }
    
    }
     
});


