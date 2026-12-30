'use strict';
app.controller('UserEntryCtrl', function($templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $scope.rowCollection=[];
    $scope.rowCollection1=[];
    var today = new Date();
    var dd = today.getDate();

    var mm = today.getMonth()+1; 
    var yyyy = today.getFullYear();
    if(dd<10) 
    {
        dd='0'+dd;
    } 

    if(mm<10) 
    {
        mm='0'+mm;
    } 
    
    today = dd+'/'+mm+'/'+yyyy;
    console.log(today);
    
    $scope.companyCodes='';
    $scope.userCodes='';
    $scope.vouchertypes='';
    $scope.departmentCodes='';
    $scope.userEntry = {
             companyCode:'',
            fromDate:today,
            toDate:today,
            userCode:'',
            vouchertype:'',
            department:''
    };

    $scope.formreset = function() {
        $scope.userEntry = {
                companyCode:'',
               fromDate:today,
               toDate:today,
               userCode:'',
               vouchertype:'' ,
               department:''
       };
    };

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
    $("#txtUserCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#txtVoucherCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    
    $scope.sumByUser = function() {
        var total = 0;
        for (count = 0; count < $scope.rowCollection.length; count++) {
          total += $scope.rowCollection[count].vouchercount;
        }
        return total;
      }
    
    $scope.getDropDownList = function() {
         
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
        $http.get('app/commonUtility/getCompanyListBYFormCode?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;    
            $timeout(function() {
                $('#txtCompanyCode').multiselect('deselectAll', false);
                $('#txtCompanyCode').multiselect('updateButtonText');
                $("#txtCompanyCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
    
        
        //User
        $("#txtUserCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtUserCode').multiselect('deselectAll', false);
        $('#txtUserCode').multiselect('updateButtonText');
        $("#txtUserCode").multiselect('rebuild');
        console.log($('#form_code_id').val());
        $http.get('app/commonUtility/getUserListByVouchersCreated').success(function(datas) {
            debugger;           
            $scope.lUserList = datas;    
            $timeout(function() {
                $('#txtUserCode').multiselect('deselectAll', false);
                $('#txtUserCode').multiselect('updateButtonText');
                $("#txtUserCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
        
        
        //User
        $("#txtDeptCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtDeptCode').multiselect('deselectAll', false);
        $('#txtDeptCode').multiselect('updateButtonText');
        $("#txtDeptCode").multiselect('rebuild');
        console.log($('#form_code_id').val());
        $http.get('app/commonUtility/getDeptList').success(function(datas) {
            debugger;           
            $scope.ldepartmentList = datas;    
            $timeout(function() {
                $('#txtDeptCode').multiselect('deselectAll', false);
                $('#txtDeptCode').multiselect('updateButtonText');
                $("#txtDeptCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
        
        //trade creditor
        
        $scope.subAccountCodeList = [];
        $("#txtVoucherCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtVoucherCode').multiselect('deselectAll', false);
        $('#txtVoucherCode').multiselect('updateButtonText');
        $("#txtVoucherCode").multiselect('rebuild');
        $http.get('app/commonUtility/getVoucherTypeList').success(function(datas) {
            debugger;           
            $scope.lvoucherTypeList = datas;
            $timeout(function() {
                $('#txtVoucherCode').multiselect('deselectAll', false);
                $('#txtVoucherCode').multiselect('updateButtonText');
                $("#txtVoucherCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
       
       
        
    };
    
    
    $scope.getDropDownList();
    
    
    $scope.submit=function(){
            debugger;
        
        $scope.userEntry.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.userEntry.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.userEntry.companyCode);
        
        $scope.userEntry.userCode='';
        if($scope.userCodes.length>0){
            $scope.userEntry.userCode=$scope.userCodes.join(",");
        }
        console.log($scope.userEntry.userCode);
        
        $scope.userEntry.vouchertype='';
        if($scope.vouchertypes.length>0){
            $scope.userEntry.vouchertype=$scope.vouchertypes.join(",");
        }
        console.log($scope.userEntry.vouchertype);
        
        $scope.userEntry.department='';
        if($scope.departmentCodes.length>0){
            $scope.userEntry.department=$scope.departmentCodes.join(",");
        }
        console.log($scope.userEntry.department);
        
        $scope.userEntry.fromDate = $('#fromDate').val();
        $scope.userEntry.toDate = $('#toDate').val();
        $scope.rowCollection=[];
        $scope.rowCollection1=[];
            $http.post('app/commonUtility/getUserEntryReport', $scope.userEntry).success(function(data) {
                if(data.success){
                    debugger;
                    $scope.rowCollection = data.lCommonUtilityBean;
                    $scope.rowCollection1= data.lCommonUtilityBean1;
                }else{
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
         
        
    }
  
    
    
    $scope.exportExcel=function(){
        debugger;
        
        $scope.userEntry.companyCode='';
        if($scope.companyCodes.length>0){
            $scope.userEntry.companyCode=$scope.companyCodes.join(",");
        }
        console.log($scope.userEntry.companyCode);
        
        $scope.userEntry.userCode='';
        if($scope.userCodes.length>0){
            $scope.userEntry.userCode=$scope.userCodes.join(",");
        }
        console.log($scope.userEntry.userCode);
        
        $scope.userEntry.vouchertype='';
        if($scope.vouchertypes.length>0){
            $scope.userEntry.vouchertype=$scope.vouchertypes.join(",");
        }
        console.log($scope.userEntry.vouchertype);
        
        $scope.userEntry.department='';
        if($scope.departmentCodes.length>0){
            $scope.userEntry.department=$scope.departmentCodes.join(",");
        }
        console.log($scope.userEntry.department);
        
        $scope.userEntry.fromDate = $('#fromDate').val();
        $scope.userEntry.toDate = $('#toDate').val();
         
            $http.post('app/commonUtility/getUserEntryReportExcel', $scope.userEntry).success(function(data) {
                if(data){
                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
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
     
    
});


