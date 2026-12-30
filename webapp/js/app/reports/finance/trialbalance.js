'use strict';
app.controller('trialBalanceCtrl', function($templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });

    $scope.companyCodes='';
    $scope.accountHeads='';
    $scope.subAcctCodes='';
    $scope.trialBalance = {
            subGroupCode:'',
            companyCode:'',
            fromDate:'',
            toDate:'',
            acctHeadCode:'',
            filterCode:'',
            relatedParty:'N',
            accountHead:'',
            accountHeads:'',
            currency:'USD',
            nilType:'WITHOUTNIL',
            viewType:'DETAILED',
            tbcheck:false,
            extbcheck:false,
            exptbcheck:false,
            exnewcheck:false
    };

    // Drill in from a Concise row (see buildConciseDrillUrl). The form is seeded
    // here, before the company list loads, so that list keeps these companies
    // instead of falling back to the base company. The report itself is run at
    // the end of the controller, once every function it needs is defined.
    $scope.drillIn = null;
    $scope.drillCompanyCodes = null;
    (function(){
        var params = $location.search();
        if(params.drill !== 'subgroup' || !params.subGroupCode || !params.companyId)
            return;

        $scope.drillIn = params;
        $scope.drillCompanyCodes = String(params.companyId).split(',');

        $scope.trialBalance.companyCode = String(params.companyId);
        $scope.trialBalance.subGroupCode = String(params.subGroupCode);
        $scope.trialBalance.fromDate = params.fromDate || '';
        $scope.trialBalance.toDate = params.toDate || '';
        $scope.trialBalance.currency = params.currency || 'USD';
        $scope.trialBalance.nilType = params.nilType || 'WITHOUTNIL';
        $scope.trialBalance.viewType = 'DETAILED';
    })();

    $scope.formreset = function() {
        $scope.trialBalance = {       
                subGroupCode:'',
                companyCode:'',
                fromDate:'',
                toDate:'',
                acctHeadCode:'',
                filterCode:'',
                relatedParty:'N',
                accountHead:'',
                accountHeads:'',
                subAcctCodes:'',
                subAcctCode:'',
                currency:'USD',
                nilType:'WITHOUTNIL',
                viewType:'DETAILED',
                tbcheck:false
        };
        $scope.cleardata('txtCompanyCode');
        $scope.cleardata('txtAccountHead');
         $scope.cleardata('txtSubAcct');
        
        
    };
    
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.companyList = [];
    $("#txtCompanyCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#txtAccountHead").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#txtSubAcct").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    
    $scope.getDropDownList = function() {
        $http.get('app/trialBalance/getSubGroupList').success(function(data) {
            $scope.subGroupList = data;
        }).error(function(data) {
        });
        
        $scope.companyGroupList = [];

        var url = 'app/companygroup/companyGroubTableList';
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
                $scope.companyGroupList = $scope.companyGroupList.concat(data.lCompanyGroupBean);
                $timeout(function () {
                    if ($scope.companyGroupList.length > 0) {
                        $scope.trialBalance.groupid = String($scope.companyGroupList[0].id);
                    }
                }, 0);
            }
        });
         
        $("#txtCompanyCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtCompanyCode').multiselect('deselectAll', false);
        $('#txtCompanyCode').multiselect('updateButtonText');
        $("#txtCompanyCode").multiselect('rebuild');
        console.log($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;    
            var defaultCompany = datas.find(function(c) { return c.baseCompany === 1; });
            // A Concise drill-in brings its own companies; keep them selected.
            $scope.companyCodes = $scope.drillCompanyCodes ? $scope.drillCompanyCodes
                : (defaultCompany ? [defaultCompany.id] : (datas.length ? [datas[0].id] : []));

            $timeout(function() {
            	 $("#txtCompanyCode option").each(function() {$(this).prop('selected', $scope.companyCodes.indexOf($(this).val().replace('string:', '')) !== -1);});
            	 console.log('companyCodes:', $scope.companyCodes);
            	 console.log('option vals:', $("#txtCompanyCode option").map(function(){ return $(this).val(); }).get());
                $("#txtCompanyCode").multiselect('rebuild');
            }, 1000, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
    
        
        //accounthead
        $("#txtAccountHead").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtAccountHead').multiselect('deselectAll', false);
        $('#txtAccountHead').multiselect('updateButtonText');
        $("#txtAccountHead").multiselect('rebuild');
        console.log($('#form_code_id').val());
        $http.get('app/trialBalance/getAccountHeadList').success(function(datas) {
            debugger;           
            $scope.accountHeadList = datas;    
            $timeout(function() {
                $('#txtAccountHead').multiselect('deselectAll', false);
                $('#txtAccountHead').multiselect('updateButtonText');
                $("#txtAccountHead").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
        
        //trade creditor
        
        $scope.subAccountCodeList = [];
        $("#txtSubAcct").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtSubAcct').multiselect('deselectAll', false);
        $('#txtSubAcct').multiselect('updateButtonText');
        $("#txtSubAcct").multiselect('rebuild');
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsALL').success(function(datas) {
            debugger;           
            $scope.subAccountCodeList = datas;
            $timeout(function() {
                $('#txtSubAcct').multiselect('deselectAll', false);
                $('#txtSubAcct').multiselect('updateButtonText');
                $("#txtSubAcct").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
       
       
        
    };
    
    
    
    $scope.getDropDownList();
    
    
    
    if($scope.trialBalance.groupid != '' && $scope.trialBalance.groupid != undefined){
        
        $("#txtCompanyCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        
        console.log($('#form_code_id').val());
        /*$http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;    
            $timeout(function() {
                $("#txtCompanyCode").multiselect('rebuild');
            }, 200, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        }); */
    }
     
     $scope.$watch('trialBalance.groupid', function(newValue, oldValue) {
         if (newValue != '' && newValue != undefined) {/*
            console.log(newValue);
          var url = 'app/companygroup/editDetList?groupId='+newValue;
          $http.get(url).success(function(data) {
        	    $scope.companyList = data.lCompanyGroupBean;
        	    $scope.companyCodes = [];
        	    angular.forEach($scope.companyList, function(bean, idx) {
        	        $scope.companyCodes.push($scope.companyList[idx].id);
        	    });
        	    $timeout(function() {
        	        $("#txtCompanyCode").multiselect('rebuild');
        	    }, 500, false);
        	    }).error(function(data) {
             
        });
            
         */} 
         
         else{
             
             
             $("#txtCompanyCode").multiselect({
                 maxHeight: 200,   
                 includeSelectAllOption: true,
                 disableIfEmpty: true,
                 enableCaseInsensitiveFiltering: true,
                 onDropdownHide: function (event) {
                     
                 }
               });
             
             console.log($('#form_code_id').val());
/*             $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                 debugger;           
                 $scope.companyList = datas;

                 $timeout(function() {
                	    $("#txtCompanyCode").multiselect('rebuild');
                	}, 500, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                 }).error(function(datas) {
             }); */
             
             
             //accounthead
             $("#txtAccountHead").multiselect({
                 maxHeight: 200,   
                 includeSelectAllOption: true,
                 disableIfEmpty: true,
                 enableCaseInsensitiveFiltering: true,
                 onDropdownHide: function (event) {
                     
                 }
               });
             $('#txtAccountHead').multiselect('deselectAll', false);
             $('#txtAccountHead').multiselect('updateButtonText');
             $("#txtAccountHead").multiselect('rebuild');
             console.log($('#form_code_id').val());
             $http.get('app/trialBalance/getAccountHeadList').success(function(datas) {
                 debugger;           
                 $scope.accountHeadList = datas;    
                 $timeout(function() {
                     $('#txtAccountHead').multiselect('deselectAll', false);
                     $('#txtAccountHead').multiselect('updateButtonText');
                     $("#txtAccountHead").multiselect('rebuild');
                 
                 }, 2, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                 }).error(function(datas) {
             });
             
             //subaccountcode
             $scope.subAccountCodeList = [];
             $("#txtSubAcct").multiselect({
                 maxHeight: 200,   
                 includeSelectAllOption: true,
                 disableIfEmpty: true,
                 enableCaseInsensitiveFiltering: true,
                 onDropdownHide: function (event) {
                     
                 }
               });
             $('#txtSubAcct').multiselect('deselectAll', false);
             $('#txtSubAcct').multiselect('updateButtonText');
             $("#txtSubAcct").multiselect('rebuild');
             $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsALL').success(function(datas) {
                 debugger;           
                 $scope.subAccountCodeList = datas;
                 $timeout(function() {
                     $('#txtSubAcct').multiselect('deselectAll', false);
                     $('#txtSubAcct').multiselect('updateButtonText');
                     $("#txtSubAcct").multiselect('rebuild');
                 
                 }, 2, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                 }).error(function(datas) {
             });
         }
     });
     
    
    /*
     * The screen has two report buttons.
     *
     *   View Report       - the long standing report, untouched. Ignores Type.
     *   View Report (New) - honours the Type pairs and the banded headings.
     *
     * Both share the sub group fetches below; isNewView decides which grid is drawn.
     */
    $scope.isNewView = false;

    $scope.submit=function(){
    	$scope.trialBalance.tbcheck=true;
        $scope.trialBalance.accountHead='';
        if($scope.accountHeads.length>0){
            $scope.trialBalance.accountHead=$scope.accountHeads.join(",");
        }
        console.log($scope.trialBalance.accountHead);

        if($scope.trialBalance.accountHead != ''){
            $scope.viewPayerWiseReport();
        }else if($scope.isRelatedParty)
            $scope.splitRelatedParty();
        else
            $scope.viewTrialBalanceReport();
    }

    /*
     * View Report (New) prints a statement rather than a drill down grid. Concise
     * stops at sub group, Detailed carries on to account head with a TOTAL under
     * each sub group. Both honour the nil choice; Main Account and Related Party
     * belong to the old report and are not applied here.
     */
    $scope.submitNew=function(){
    	$scope.trialBalance.tbcheck=true;

        if($scope.trialBalance.viewType == 'CONCISE')
            $scope.viewConciseReport();
        else
            $scope.viewDetailedReport();
    }

    // jqGrid keeps the colModel it was first built with, so the grid has to be torn
    // down before the two reports can swap column sets.
    $scope.unloadTrialBalanceGrid = function(){
        var grid = $("#trialBalanceGrid");
        if(grid.length > 0 && grid[0].grid){
            grid.jqGrid('GridUnload');
        }
    };

    // Shared validation for every Type. Returns false and reports the problem when
    // the mandatory Company / date range is missing.
    $scope.prepareTrialBalanceRequest = function(){
        $scope.trialBalance.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.trialBalance.companyCode=$scope.companyCodes.join(",");
        }

        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();

        if($scope.trialBalance.companyCode == ''){
            logger.logError("Please select Company");
            $scope.trialBalance.tbcheck=false;
            return false;
        }

        if($scope.trialBalance.toDate == '' || $scope.trialBalance.fromDate == ''){
            logger.logError("Please select valid date range");
            $scope.trialBalance.tbcheck=false;
            return false;
        }

        return true;
    };

    // Detailed : group head > sub group > account head, with a TOTAL under each
    // sub group, a section total per group head and a grand total.
    $scope.viewDetailedReport = function(){
        debugger;

        if(!$scope.prepareTrialBalanceRequest())
            return;

        $scope.loadDetailedStatement($scope.trialBalance);
    };

    // Fetch and draw the Detailed statement for an already validated request.
    // Split out so a Concise drill-in can open straight onto it without going
    // through the form, whose date and company fields are still loading.
    $scope.loadDetailedStatement = function(request){
        $http.post('app/trialBalance/getTrialBalanceReportDetailed', request).success(function(data) {
            if(data.success){
                debugger;
                console.log(data.lTrialBalanceConciseList);
                $scope.unloadTrialBalanceGrid();
                $scope.populateStatementGrid(data.lTrialBalanceConciseList);
            }
            $scope.trialBalance.tbcheck=false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.trialBalance.tbcheck=false;
        });
    };

    // Concise : group head wise statement with section and grand totals.
    $scope.viewConciseReport = function(){
        debugger;

        if(!$scope.prepareTrialBalanceRequest())
            return;

        $http.post('app/trialBalance/getTrialBalanceReportConcise', $scope.trialBalance).success(function(data) {
            if(data.success){
                debugger;
                console.log(data.lTrialBalanceConciseList);
                $scope.unloadTrialBalanceGrid();
                $scope.populateStatementGrid(data.lTrialBalanceConciseList);
            }
            $scope.trialBalance.tbcheck=false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.trialBalance.tbcheck=false;
        });
    };

    $scope.viewPayerWiseReport = function(){
        debugger;
        
        $scope.trialBalance.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.trialBalance.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.trialBalance.companyCode);
        
        $scope.trialBalance.subAcctCode='';
        if($scope.subAcctCodes.length>0){
            $scope.trialBalance.subAcctCode=$scope.subAcctCodes.join(",");
        }
        console.log($scope.trialBalance.subAcctCode);
        
        $scope.trialBalance.accountHead='';
        if($scope.accountHeads.length>0){
            $scope.trialBalance.accountHead=$scope.accountHeads.join(",");
        }
        console.log($scope.trialBalance.accountHead);
        
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        if($scope.trialBalance.companyCode !=''){
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != ''  ){
            $http.post('app/trialBalance/getTrialBalanceReportPayerWise', $scope.trialBalance).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lTrialBalanceAHLevelList);
                    $scope.unloadTrialBalanceGrid();
                    $scope.populateTrialBalanceGrid(data.lTrialBalanceAHLevelList);
                    $scope.trialBalance.tbcheck=false;
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.tbcheck=false;
            });
        }else{
           if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
           $scope.trialBalance.tbcheck=false;
        }
        }else{
            logger.logError("Please select Company");
            $scope.trialBalance.tbcheck=false;
        }
    };
    
    
    $scope.viewTrialBalanceReport = function(){
        debugger;
        
        $scope.trialBalance.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.trialBalance.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.trialBalance.companyCode);
        
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        if($scope.trialBalance.companyCode !=''){
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != '' /*&& $scope.trialBalance.companyCode !=''*/){
            var sgUrl = ($scope.trialBalance.currency == 'AED') ? 'app/trialBalance/getTrialBalanceReportAed' : 'app/trialBalance/getTrialBalanceReport';
            $http.post(sgUrl, $scope.trialBalance).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lTrialBalanceSGLevelList);
                    $scope.unloadTrialBalanceGrid();
                    $scope.populateTrialBalanceGrid(data.lTrialBalanceSGLevelList);
                    $scope.trialBalance.tbcheck=false;
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.tbcheck=false;
            });
        }else{
           /* if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else*/ if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.trialBalance.tbcheck=false;
        }
        }else{
            logger.logError("Please select Company");
            $scope.trialBalance.tbcheck=false;
        }
    };
    
    $scope.splitRelatedParty = function(){
        debugger;
        $scope.trialBalance.relatedParty ='Y';
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        
        $scope.trialBalance.companyCode='';
        if($scope.txtCompanyCode.length>0){
            $scope.trialBalance.companyCode=$scope.txtCompanyCode.join(",");
        }
        
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != '' /*&& $scope.trialBalance.companyCode !=''*/){
            $http.post('app/trialBalance/getTrialBalanceReportRPSplitup', $scope.trialBalance).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lTrialBalanceSGLevelList);
                    $scope.unloadTrialBalanceGrid();
                    $scope.populateTrialBalanceGrid(data.lTrialBalanceSGLevelList);
                    $scope.trialBalance.tbcheck=false;
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.tbcheck=false;
            });
        }else{
            /*if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else*/ if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.trialBalance.tbcheck=false;
        }
    };
    
    $scope.exportExcel=function(){
    	$scope.trialBalance.extbcheck=true;
        if($scope.isRelatedParty)
            $scope.exportTBExcelRPSplitup();
        else
            $scope.exportTBExcel();
    }
    
    $scope.exportTBExcel = function(){
        debugger;
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        $scope.trialBalance.companyCode='';
        
        $scope.trialBalance.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.trialBalance.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.trialBalance.companyCode);
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != '' /*&& $scope.trialBalance.companyCode !=''*/){
            $http.post('app/trialBalance/exportTBExcel', $scope.trialBalance).success(function(data) {
            	
            	$scope.exportedFileName = data;  // store for binding	
            	
                if($scope.exportedFileName && $scope.exportedFileName !== ""){
                    debugger;
                 // trigger <a> click
                    $timeout(function() {
                        $('#TBExport').simulateClick('click')
                    }, 100);                   
                    logger.logSuccess("Exported successfully!");
                    $scope.trialBalance.extbcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.trialBalance.extbcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.extbcheck=false;
            });
        }else{
            /*if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else*/ if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
        }
    }
    
    $scope.exportTBExcelRPSplitup = function(){
        debugger;
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != '' /*&& $scope.trialBalance.companyCode !=''*/){
            $http.post('app/trialBalance/exportTBExcelSplitRP', $scope.trialBalance).success(function(data) {
                if(data){
                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.trialBalance.tbcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.trialBalance.tbcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.tbcheck=false;
            });
        }else{
            /*if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')
                logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else */if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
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
    
    $scope.exportExcelWithPlain = function(){
    	 $scope.trialBalance.exptbcheck=true;
        debugger;
        $scope.trialBalance.fromDate = $('#fromDate').val();
        $scope.trialBalance.toDate = $('#toDate').val();
        $scope.trialBalance.companyCode='';
        
        $scope.trialBalance.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.trialBalance.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.trialBalance.companyCode);
        

        $scope.trialBalance.subAcctCode='';
        if($scope.subAcctCodes.length>0){
            $scope.trialBalance.subAcctCode=$scope.subAcctCodes.join(",");
        }
        console.log($scope.trialBalance.subAcctCode);
        
        $scope.trialBalance.accountHead='';
        if($scope.accountHeads.length>0){
            $scope.trialBalance.accountHead=$scope.accountHeads.join(",");
        }
        console.log($scope.trialBalance.accountHead);
        
        if($scope.trialBalance.toDate !='' && $scope.trialBalance.fromDate != ''){
            $http.post('app/trialBalance/exportTBExcelWithPlain', $scope.trialBalance).success(function(data) {
            	
            	$scope.exportedFileName = data;
            	
            	if($scope.exportedFileName && $scope.exportedFileName !== ""){
                    debugger;
                 // Trigger download
                    $timeout(function() {
                        $('#TBExportWithPlain').simulateClick('click')
                    }, 100);
                    
                    logger.logSuccess("Exported successfully!");
                    $scope.trialBalance.exptbcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.trialBalance.exptbcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.trialBalance.exptbcheck=false;
            });
        }else{
            if(($scope.trialBalance.toDate =='' || $scope.trialBalance.fromDate == '') && $scope.trialBalance.companyCode =='')

            	logger.logError("Please select Company and valid date range");
            else if($scope.trialBalance.companyCode =='')
                logger.logError("Please select Company");
            else if($scope.trialBalance.toDate =='' && $scope.trialBalance.fromDate == '')
                logger.logError("Please select valid date range");
            $scope.trialBalance.exptbcheck=false;
        }
    }

    // Export Excel (New) : writes the View Report (New) statement. The server
    // rebuilds it from the same Type on the bean, so the sheet matches the grid
    // whether or not the report has been viewed first.
    $scope.exportExcelNew = function(){
        debugger;
        $scope.trialBalance.exnewcheck=true;

        if(!$scope.prepareTrialBalanceRequest()){
            $scope.trialBalance.exnewcheck=false;
            return;
        }

        $http.post('app/trialBalance/exportTBExcelNew', $scope.trialBalance).success(function(data) {

            $scope.exportedFileName = data;

            if($scope.exportedFileName && $scope.exportedFileName !== ""){
                $timeout(function() {
                    $('#TBExportNew').simulateClick('click')
                }, 100);
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logSuccess("Failed to export");
            }
            $scope.trialBalance.exnewcheck=false;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.trialBalance.exnewcheck=false;
        });
    }

    // ================================================================
    // View Report : the long standing three level drill down.
    // Left as it was; View Report (New) is built separately below so
    // changes there cannot regress this one.
    // ================================================================
    $scope.populateTrialBalanceGrid = function (sgListData) {

        var companyCode = $("#companyCode").val();
        debugger;

        if (companyCode == 'C0029' || companyCode == 'C0033') {
            $scope.currencCode = "(MYR)";
        } else if ($scope.trialBalance.currency == 'AED') {
            $scope.currencCode = " (AED)";
        } else {
            $scope.currencCode = "";
        }

        $("#trialBalanceGrid").jqGrid({
            data: sgListData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview: true,

            // ============================
            // LAYER 1 HEADERS (RE-ARRANGED)
            // ============================
            colNames: [
                'Sub Group Head Code ',
                'Sub Group Head Name ',

                'Op Bal Debit' + $scope.currencCode,
                'Op Bal Credit' + $scope.currencCode,

                'Opening Balance' + $scope.currencCode,
                'Debit' + $scope.currencCode,
                'Credit' + $scope.currencCode,

                'Clo Bal Debit' + $scope.currencCode,
                'Clo Bal Credit' + $scope.currencCode,

                'Closing Balance' + $scope.currencCode,

                'Related Party'
            ],

            // ============================
            // LAYER 1 COLUMNS (RE-ARRANGED)
            // ============================
            colModel: [
                { name: 'subGroupCode', index: 'subGroupCode', width: 80, align: "left", searchoptions: { sopt: ['cn'] }, classes: 'level_class1' },
                { name: 'subGroupName', index: 'subGroupName', width: 80, align: "left", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1' },

                // Opening Balance Debit
                {
                    name: 'usdOpeningBalDebit', index: 'usdOpeningBalDebit', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Opening Balance Credit
                {
                    name: 'usdOpeningBalCredit', index: 'usdOpeningBalCredit', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Opening Balance
                {
                    name: 'openingBalance', index: 'openingBalance', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Debit
                {
                    name: 'debitAmount', index: 'debitAmount', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Credit
                {
                    name: 'creditAmount', index: 'creditAmount', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Closing Balance Debit
                {
                    name: 'usdClosingBalDebit', index: 'usdClosingBalDebit', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Closing Balance Credit
                {
                    name: 'usdClosingBalCredit', index: 'usdClosingBalCredit', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                // Closing Balance (LAST)
                {
                    name: 'currentBalance', index: 'currentBalance', width: 80, align: "right",
                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class1',
                    formatter: 'currency',
                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                },

                { name: 'relatedParty', index: 'relatedParty', width: 80, align: "right", searchoptions: { sopt: ['cn'] }, hidden: true, classes: 'level_class1' }
            ],

            pager: "#trialBalancePage",
            viewrecords: true,
            ignoreCase: true,

            subGrid: true,
            subGridOptions: {
                "plusicon": 'ui-icon-plus',
                "minusicon": 'ui-icon-minus'
            },

            footerrow: true,

            // ============================
            // LAYER 1 FOOTER TOTALS
            // ============================
            loadComplete: function () {

                var $grid = $('#trialBalanceGrid');

                var opBal = $grid.jqGrid('getCol', 'openingBalance', false, 'sum');

                var opBalDebit = $grid.jqGrid('getCol', 'usdOpeningBalDebit', false, 'sum');
                var opBalCredit = $grid.jqGrid('getCol', 'usdOpeningBalCredit', false, 'sum');

                var credit = $grid.jqGrid('getCol', 'creditAmount', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'debitAmount', false, 'sum');

                var clsBal = $grid.jqGrid('getCol', 'currentBalance', false, 'sum');

                var clsBalDebit = $grid.jqGrid('getCol', 'usdClosingBalDebit', false, 'sum');
                var clsBalCredit = $grid.jqGrid('getCol', 'usdClosingBalCredit', false, 'sum');

                // Safe parse + format
                opBal = parseFloat(opBal || 0).toFixed(2);
                opBalDebit = parseFloat(opBalDebit || 0).toFixed(2);
                opBalCredit = parseFloat(opBalCredit || 0).toFixed(2);

                debit = parseFloat(debit || 0).toFixed(2);
                credit = parseFloat(credit || 0).toFixed(2);

                clsBal = parseFloat(clsBal || 0).toFixed(2);
                clsBalDebit = parseFloat(clsBalDebit || 0).toFixed(2);
                clsBalCredit = parseFloat(clsBalCredit || 0).toFixed(2);

                // Footer set
                $(this).jqGrid('footerData', 'set', {
                    subGroupCode: '',
                    subGroupName: 'Total',

                    usdOpeningBalDebit: opBalDebit,
                    usdOpeningBalCredit: opBalCredit,

                    openingBalance: opBal,
                    debitAmount: debit,
                    creditAmount: credit,

                    usdClosingBalDebit: clsBalDebit,
                    usdClosingBalCredit: clsBalCredit,

                    currentBalance: clsBal
                });

                // ============================
                // HIGHLIGHT LOGIC (UNCHANGED)
                // ============================
                var celValue = $('#trialBalanceGrid').getCol('subGroupCode', true);
                var grid = $('#trialBalanceGrid');

                if (celValue != undefined) {
                    debugger;
                    for (var i = 0; i < celValue.length; i++) {

                        var highlightid = celValue[i].id;
                        var highlightvalue = celValue[i].value;

                        if (highlightvalue == "RELATED PARTY") {

                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "subGroupCode", "", { 'background-color': '#FFFF00', 'color': '#000000', 'background-image': 'none', 'opacity': '0.75' });
                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "subGroupName", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });

                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "usdOpeningBalDebit", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });
                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "usdOpeningBalCredit", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });

                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "openingBalance", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });
                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "debitAmount", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });
                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "creditAmount", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });

                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "usdClosingBalDebit", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });
                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "usdClosingBalCredit", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });

                            $("#trialBalanceGrid").jqGrid('setCell', highlightid, "currentBalance", "", { 'background-color': '#FFFF00', 'color': '#FFFF00', 'background-image': 'none', 'opacity': '0.75' });

                            $('tr#' + highlightid, grid).children("td.sgcollapsed").html("")
                                .removeClass('ui-sgcollapsed sgcollapsed');
                        }
                    }
                }
            },

            // ============================
            // SUBGRID (Layer 2)
            // ============================
            subGridRowExpanded: function (subgrid_id, row_id) {

                debugger;

                var subgrid_table_id, pager_id;
                subgrid_table_id = subgrid_id + "_t";
                pager_id = "p_" + subgrid_table_id;

                var rowData = jQuery('#trialBalanceGrid').jqGrid('getRowData', row_id);
                $scope.trialBalance.filterCode = rowData.subGroupCode;

                var Ahurl = '';
                if ($scope.trialBalance.relatedParty == 'N') {
                    Ahurl = ($scope.trialBalance.currency == 'AED') ? 'app/trialBalance/getTrialBalanceAHLevelAed' : 'app/trialBalance/getTrialBalanceAHLevel';
                } else {
                    if (rowData.relatedParty == 'Y')
                        Ahurl = 'app/trialBalance/getTrialBalanceAHLevelRPonly';
                    else
                        Ahurl = 'app/trialBalance/getTrialBalanceAHLevelExcludeRp';
                }

                $("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table><div id='" + pager_id + "' class='scroll'></div>");

                $http.post(Ahurl, $scope.trialBalance).success(function (data) {

                    if (data.success) {

                        debugger;
                        var tbAHlevelDataList = data.lTrialBalanceAHLevelList;

                        $("#" + subgrid_table_id).jqGrid({
                            datatype: "local",
                            data: tbAHlevelDataList,

                            // ============================
                            // LAYER 2 HEADERS (RE-ARRANGED)
                            // ============================
                            colNames: [
                                'Acct Head Code',
                                'Acct Head Name',

                                'Op Bal Debit' + $scope.currencCode,
                                'Op Bal Credit' + $scope.currencCode,

                                'Opening Bal' + $scope.currencCode,
                                'Debit' + $scope.currencCode,
                                'Credit' + $scope.currencCode,

                                'Clo Bal Debit' + $scope.currencCode,
                                'Clo Bal Credit' + $scope.currencCode,

                                'Closing Bal' + $scope.currencCode,

                                'Related Party'
                            ],

                            // ============================
                            // LAYER 2 COLUMNS (RE-ARRANGED)
                            // ============================
                            colModel: [
                                { name: 'acctHeadCode', index: 'acctHeadCode', width: 200, align: "left", searchoptions: { sopt: ['cn'] }, classes: 'level_class2' },
                                { name: 'acctHeadName', index: 'acctHeadName', width: 200, align: "left", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2' },

                                {
                                    name: 'usdOpeningBalDebit', index: 'usdOpeningBalDebit', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'usdOpeningBalCredit', index: 'usdOpeningBalCredit', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'openingBalance', index: 'openingBalance', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'debitAmount', index: 'debitAmount', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'creditAmount', index: 'creditAmount', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'usdClosingBalDebit', index: 'usdClosingBalDebit', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                {
                                    name: 'usdClosingBalCredit', index: 'usdClosingBalCredit', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                // Closing Balance (LAST)
                                {
                                    name: 'currentBalance', index: 'currentBalance', width: 200, align: "right",
                                    searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class2',
                                    formatter: 'currency',
                                    formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                },

                                { name: 'relatedParty', index: 'relatedParty', width: 80, align: "right", searchoptions: { sopt: ['cn'] }, hidden: true, classes: 'level_class2' }
                            ],

                            onCellSelect: function (rowid, iCol) {

                                debugger;

                                var cm = jQuery("#" + subgrid_table_id).jqGrid("getGridParam", "colModel");
                                var accountCell = jQuery("#" + subgrid_table_id).jqGrid("getCell", rowid, "acctHeadCode");
                                var colName = cm[iCol];

                                console.log(colName);

                                var acccode = accountCell;
                                $scope.screen = "profitAndLoss"
                                $scope.companyId = $scope.trialBalance.companyCode;

                                if ($scope.trialBalance.fromDate != null && $scope.trialBalance.fromDate != "") {
                                    $scope.fromDate = $scope.trialBalance.fromDate;
                                }

                                if ($scope.trialBalance.toDate != null && $scope.trialBalance.toDate != "" && $scope.trialBalance.toDate != undefined) {
                                    $scope.toDate = $scope.trialBalance.toDate;
                                }

                                $scope.subGroupCode = acccode;
                                $scope.groupCode = acccode;

                                var url = '/MARSALINER/#/reports/finance/generalLedgeraccountgroup?companyId='
                                    + $scope.companyId + '&subGroupCode=' + $scope.subGroupCode
                                    + '&fromDate=' + $scope.fromDate + '&toDate=' + $scope.toDate
                                    + '&screen=' + $scope.screen;

                                window.open(url);
                            },

                            autowidth: true,
                            height: '100%',
                            pager: pager_id,
                            sortname: 'num',
                            sortorder: "asc",

                            // ============================
                            // SUBGRID (Layer 3)
                            // ============================
                            subGrid: true,
                            subGridOptions: {
                                "plusicon": 'ui-icon-plus',
                                "minusicon": 'ui-icon-minus'
                            },

                            subGridRowExpanded: function (subgrid_child_id, row_id) {

                                debugger;

                                var subgridchild_table_id, pager_id;
                                subgridchild_table_id = subgrid_child_id + "_t";
                                pager_id = "p_" + subgridchild_table_id;

                                var ahrowData = jQuery('#' + subgrid_table_id).jqGrid('getRowData', row_id);
                                $scope.trialBalance.acctHeadCode = ahrowData.acctHeadCode;

                                var transactionURL = '';
                                if ($scope.trialBalance.relatedParty == 'N') {
                                    transactionURL = ($scope.trialBalance.currency == 'AED') ? 'app/trialBalance/getTrialBalanceSALevelAed' : 'app/trialBalance/getTrialBalanceSALevel';
                                } else {
                                    if (ahrowData.relatedParty == 'Y')
                                        transactionURL = 'app/trialBalance/getTrialBalanceSALevelRPonly';
                                    else
                                        transactionURL = 'app/trialBalance/getTrialBalanceSALevelExcludeRP';
                                }

                                $("#" + subgrid_child_id).html("<table id='" + subgridchild_table_id + "' class='scroll'></table><div id='" + pager_id + "' class='scroll'></div>");

                                $http.post(transactionURL, $scope.trialBalance).success(function (data) {

                                    if (data.success) {

                                        debugger;
                                        var tbTransactionlevelDataList = data.lTrialBalanceTransactionLevelList;

                                        $("#" + subgridchild_table_id).jqGrid({
                                            datatype: "local",
                                            data: tbTransactionlevelDataList,

                                            // ============================
                                            // LAYER 3 HEADERS (UPDATED + RE-ARRANGED)
                                            // ============================
                                            colNames: [
                                                'Sub Account code',
                                                'Sub Account Name',

                                                'Op Bal Debit' + $scope.currencCode,
                                                'Op Bal Credit' + $scope.currencCode,

                                                'Opening Bal' + $scope.currencCode,
                                                'Debit' + $scope.currencCode,
                                                'Credit' + $scope.currencCode,

                                                'Clo Bal Debit' + $scope.currencCode,
                                                'Clo Bal Credit' + $scope.currencCode,

                                                'Closing Bal' + $scope.currencCode
                                            ],

                                            // ============================
                                            // LAYER 3 COLUMNS (UPDATED + RE-ARRANGED)
                                            // ============================
                                            colModel: [
                                                { name: 'subAccountCode', index: 'subAccountCode', width: 200, align: "left", searchoptions: { sopt: ['cn'] }, classes: 'level_class3 cursor-pointer' },
                                                { name: 'subAccountName', index: 'subAccountName', width: 200, align: "left", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3' },

                                                // Op Bal Debit
                                                { name: 'usdOpeningBalDebit', index: 'usdOpeningBalDebit', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Op Bal Credit
                                                { name: 'usdOpeningBalCredit', index: 'usdOpeningBalCredit', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Opening Bal
                                                { name: 'openingBalance', index: 'openingBalance', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Debit
                                                { name: 'debitAmount', index: 'debitAmount', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Credit
                                                { name: 'creditAmount', index: 'creditAmount', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Clo Bal Debit
                                                { name: 'usdClosingBalDebit', index: 'usdClosingBalDebit', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Clo Bal Credit
                                                { name: 'usdClosingBalCredit', index: 'usdClosingBalCredit', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                },

                                                // Closing Bal (LAST)
                                                { name: 'currentBalance', index: 'currentBalance', width: 200, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false, classes: 'level_class3',
                                                    formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
                                                }
                                            ],

                                            onCellSelect: function (rowid, iCol) {

                                                debugger;

                                                var cm2 = jQuery("#" + subgrid_table_id).jqGrid("getGridParam", "colModel");
                                                var accountCell = jQuery("#" + subgrid_table_id).jqGrid("getCell", 1, "acctHeadCode");
                                                var subAccountCodeCell = jQuery("#" + subgridchild_table_id).jqGrid("getCell", rowid, "subAccountCode");

                                                var acccode = accountCell;
                                                var subAccountCode = subAccountCodeCell;

                                                $scope.screen = "profitAndLoss"
                                                $scope.companyId = $scope.trialBalance.companyCode;

                                                if ($scope.trialBalance.fromDate != null && $scope.trialBalance.fromDate != "") {
                                                    $scope.fromDate = $scope.trialBalance.fromDate;
                                                }

                                                if ($scope.trialBalance.toDate != null && $scope.trialBalance.toDate != "" && $scope.trialBalance.toDate != undefined) {
                                                    $scope.toDate = $scope.trialBalance.toDate;
                                                }

                                                $scope.subGroupCode = acccode;
                                                $scope.groupCode = acccode;
                                                $scope.subAccountCode = subAccountCode;

                                                var url = '/MARSALINER/#/reports/finance/generalLedgeraccountgroup?companyId='
                                                    + $scope.companyId + '&subGroupCode=' + $scope.subGroupCode
                                                    + '&fromDate=' + $scope.fromDate + '&toDate=' + $scope.toDate
                                                    + '&screen=' + $scope.screen + '&subAcctCode=' + $scope.subAccountCode;

                                                window.open(url);
                                            },

                                            autowidth: true,
                                            height: '100%',
                                            pager: pager_id,
                                            sortname: 'num',
                                            sortorder: "asc"
                                        }).jqGrid('setGridParam', { data: tbTransactionlevelDataList }).trigger("reloadGrid");
                                    }

                                }).error(function (tbAHlevelDataList) {
                                });
                            }

                        }).jqGrid('setGridParam', { data: tbAHlevelDataList }).trigger("reloadGrid");
                    }

                }).error(function (tbAHlevelDataList) {
                });
            }

        }).jqGrid('setGridParam', { data: sgListData }).trigger("reloadGrid");

        // jqGrid ignores colNames when the grid already exists, so on a currency switch
        // (USD -> AED) the header labels would stay stale. Update them directly every view.
        var _sfx = $scope.currencCode || '';
        var _tbg = $("#trialBalanceGrid");
        _tbg.jqGrid('setLabel', 'usdOpeningBalDebit',  'Op Bal Debit' + _sfx);
        _tbg.jqGrid('setLabel', 'usdOpeningBalCredit', 'Op Bal Credit' + _sfx);
        _tbg.jqGrid('setLabel', 'openingBalance',      'Opening Balance' + _sfx);
        _tbg.jqGrid('setLabel', 'debitAmount',         'Debit' + _sfx);
        _tbg.jqGrid('setLabel', 'creditAmount',        'Credit' + _sfx);
        _tbg.jqGrid('setLabel', 'usdClosingBalDebit',  'Clo Bal Debit' + _sfx);
        _tbg.jqGrid('setLabel', 'usdClosingBalCredit', 'Clo Bal Credit' + _sfx);
        _tbg.jqGrid('setLabel', 'currentBalance',      'Closing Balance' + _sfx);
    }

    // Puts the Opening Balance / Current Period / Closing Balance band over each
    // Debit + Credit pair. Used by every level of every Type so the three tiers of
    // the drill down and the flat statements read the same way.
    $scope.applyBalanceGroupHeaders = function (gridId) {

        var sfx = $scope.currencCode || '';

        $(gridId).jqGrid('setGroupHeaders', {
            useColSpanStyle: true,
            groupHeaders: [
                { startColumnName: 'usdOpeningBalDebit', numberOfColumns: 2, titleText: 'Opening Balance' + sfx },
                { startColumnName: 'debitAmount',        numberOfColumns: 2, titleText: 'Current Period' + sfx },
                { startColumnName: 'usdClosingBalDebit', numberOfColumns: 2, titleText: 'Closing Balance' + sfx }
            ]
        });
    };

    // Same General Ledger link the drill down grid opens: the screen reads the
    // account head code out of the subGroupCode parameter and works out the sub
    // group from its first four characters.
    $scope.buildGeneralLedgerUrl = function (acctHeadCode) {
        return '/MARSALINER/#/reports/finance/generalLedgeraccountgroup?companyId=' + $scope.trialBalance.companyCode
            + '&subGroupCode=' + acctHeadCode
            + '&fromDate=' + $scope.trialBalance.fromDate
            + '&toDate=' + $scope.trialBalance.toDate
            + '&screen=profitAndLoss';
    };

    // Concise rows are sub groups, and neither General Ledger screen can open on a
    // sub group (the account group ledger matches ACCOUNT_HEAD exactly). So a
    // Concise row opens this report again as Detailed for just that sub group,
    // where each account then links on to the General Ledger.
    $scope.buildConciseDrillUrl = function (subGroupCode) {
        return '/MARSALINER/#/reports/finance/trailbalance?drill=subgroup'
            + '&companyId=' + $scope.trialBalance.companyCode
            + '&subGroupCode=' + subGroupCode
            + '&fromDate=' + $scope.trialBalance.fromDate
            + '&toDate=' + $scope.trialBalance.toDate
            + '&currency=' + ($scope.trialBalance.currency || 'USD')
            + '&nilType=' + ($scope.trialBalance.nilType || 'WITHOUTNIL');
    };

    $scope.escapeHtml = function (value) {
        return String(value === null || value === undefined ? '' : value)
            .replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');
    };

    // Particulars cell. Detail rows become links: a Detailed account row opens the
    // General Ledger, a Concise sub group row opens the Detailed statement for
    // that sub group. Section, sub group heading and total rows stay plain text.
    $scope.particularsFormatter = function (cellValue, options, rowObject) {

        var label = $scope.escapeHtml(cellValue);

        if (!rowObject || rowObject.rowType != 'DETAIL')
            return label;

        var href = '';
        if (rowObject.acctHeadCode)
            href = $scope.buildGeneralLedgerUrl(rowObject.acctHeadCode);
        else if (rowObject.subGroupCode)
            href = $scope.buildConciseDrillUrl(rowObject.subGroupCode);

        if (!href)
            return label;

        return '<a class="tb-stmt-link" target="_blank" href="' + $scope.escapeHtml(href) + '">' + label + '</a>';
    };

    // Shared numeric column definition for the flat (non drill down) Types.
    // blankWhenEmpty lets the concise section banners clear their figures: the
    // currency formatter otherwise falls back to the locale default of 0.00.
    $scope.balanceColumn = function (name, rowClass, blankWhenEmpty) {

        var options = { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 };

        if (blankWhenEmpty)
            options.defaultValue = '';

        return {
            name: name, index: name, width: 80, align: "right",
            searchoptions: { sopt: ['cn'] }, hidden: false, classes: rowClass,
            formatter: 'currency',
            formatoptions: options
        };
    };

    $scope.resolveCurrencyCode = function () {
        var companyCode = $("#companyCode").val();

        if (companyCode == 'C0029' || companyCode == 'C0033') {
            $scope.currencCode = "(MYR)";
        } else if ($scope.trialBalance.currency == 'AED') {
            $scope.currencCode = " (AED)";
        } else {
            $scope.currencCode = "";
        }
    };

    // ================================================================
    // LAYOUT : CONCISE and DETAILED
    // Both print a statement with the same columns; only the depth
    // differs. The service already inserted the section, sub group,
    // sub total, section total and grand total rows and tagged each one
    // through rowType, so the grid only has to style them.
    // ================================================================
    $scope.populateStatementGrid = function (statementData) {

        debugger;

        $scope.resolveCurrencyCode();

        $("#trialBalanceGrid").jqGrid({
            data: statementData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 1000000,
            rowList: [],
            multiselect: false,
            loadonce: true,
            gridview: true,

            colNames: [
                'Particulars',
                'Debit',
                'Credit',
                'Debit',
                'Credit',
                'Debit',
                'Credit',
                'Row Type',
                'Acct Head Code',
                'Sub Group Code'
            ],

            colModel: [
                { name: 'particulars', index: 'particulars', width: 260, align: "left", sortable: false,
                    formatter: $scope.particularsFormatter },

                $scope.balanceColumn('usdOpeningBalDebit', '', true),
                $scope.balanceColumn('usdOpeningBalCredit', '', true),

                $scope.balanceColumn('debitAmount', '', true),
                $scope.balanceColumn('creditAmount', '', true),

                $scope.balanceColumn('usdClosingBalDebit', '', true),
                $scope.balanceColumn('usdClosingBalCredit', '', true),

                { name: 'rowType', index: 'rowType', width: 80, hidden: true },
                { name: 'acctHeadCode', index: 'acctHeadCode', width: 80, hidden: true },
                { name: 'subGroupCode', index: 'subGroupCode', width: 80, hidden: true }
            ],

            pager: "#trialBalancePage",
            viewrecords: true,
            ignoreCase: true,
            sortable: false,

            loadComplete: function () {

                var grid = $('#trialBalanceGrid');
                var rowTypes = grid.jqGrid('getCol', 'rowType', true);

                if (rowTypes == undefined)
                    return;

                for (var i = 0; i < rowTypes.length; i++) {

                    var rowId = rowTypes[i].id;
                    var rowType = rowTypes[i].value;

                    if (!rowType)
                        continue;

                    // Styling lives in app-theme.css so the statement can be themed
                    // without touching the controller.
                    $('tr#' + rowId, grid).addClass('tb-stmt-' + rowType.toLowerCase());

                    // Section and sub group headings carry no figures of their own.
                    if (rowType == 'SECTION' || rowType == 'SUBGROUP')
                        $scope.blankStatementFigures(grid, rowId);
                }
            }

        }).jqGrid('setGridParam', { data: statementData }).trigger("reloadGrid");

        $scope.applyBalanceGroupHeaders("#trialBalanceGrid");
    };
    // Heading rows carry no figures of their own. setCell skips an empty
    // value unless forceupd is passed, hence the trailing true.
    $scope.blankStatementFigures = function (grid, rowId) {
        var blankCols = ['usdOpeningBalDebit', 'usdOpeningBalCredit', 'debitAmount',
                         'creditAmount', 'usdClosingBalDebit', 'usdClosingBalCredit'];

        for (var c = 0; c < blankCols.length; c++) {
            grid.jqGrid('setCell', rowId, blankCols[c], '', '', {}, true);
        }
    };

    // Concise drill-in: open straight onto the Detailed statement for the sub
    // group that was clicked. The request is built from the link, not the form,
    // because the date pickers and the company list have not settled yet.
    if($scope.drillIn){
        $scope.trialBalance.tbcheck=true;
        $scope.loadDetailedStatement(angular.extend({}, $scope.trialBalance));
    }

});


