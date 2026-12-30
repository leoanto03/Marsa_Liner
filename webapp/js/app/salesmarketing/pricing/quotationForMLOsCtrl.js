'use strict';
app.controller('QuotationForMLOsSearchCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    $scope.payer='';
    $scope.port =[];
    $scope.customer =[];
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.quotationTypeList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        

    }
    $scope.getQuotationType();
    $scope.companyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
        
        

    }
    $scope.getCompanyData();
    $scope.customerTypeList=[];
    $scope.getCustomerType = function() {
        var data = {};
        data["id"] = "MLO";
        data["text"] = "MLO";
        $scope.customerTypeList.push(data);
        data = {};
        data["id"] = "NVOCC";
        data["text"] = "NVOCC";
        $scope.customerTypeList.push(data);
        data = {};
        data["id"] = "JV";
        data["text"] = "JV";
        $scope.customerTypeList.push(data);
        data = {};
        data["id"] = "AGENT";
        data["text"] = "AGENT";
        $scope.customerTypeList.push(data);
        
    }
    
    $scope.getCustomerType();
    
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.generateSel('pol_id');
    $scope.generateSel('service_id');
    $scope.generateSel('mlo_id');
    $scope.generateSel('pod_id');
    $scope.generateSel('podIso_id');
    $scope.generateSel('polIso_id');
  
    $scope.dropdown = function() {

        $('#validFromDate').datetimepicker({
            format : 'DD/MM/YYYY',  pickTime : false
        })
        $('#validToDate').datetimepicker({
            format : 'DD/MM/YYYY',  pickTime : false
        })
        var templist = [];
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;     
            $scope.cleardata('pol_id');
            $scope.cleardata('pod_id');
        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            $scope.cleardata('mlo_id');
        }).error(function(data) {

        });
       
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
            $scope.cleardata('podIso_id');
            $scope.cleardata('polIso_id');
        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean; 
            $scope.cleardata('service_id');
        }).error(function(data) {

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


    $scope.dropdown();
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    $scope.quotatMlo={
            quotationType:'',
            pol:'',
            pod:'',
            service:'',
            validTo:'',
            validFrom:'',
            mlo:'',
            customerType:'',
            polIso:'',
            podIso:'',
            servicehub:''
    }
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
   
    $scope.clearalldata=function(){
        $scope.quotatMlo={
                quotationType:'',
                pol:'',
                pod:'',
                service:'',
                validTo:'',
                validFrom:'',
                mlo:'',
                customerType:'',
                polIso:'',
                podIso:'',
                servicehub:''
        }
        $scope.cleardata('pol_id');
        $scope.cleardata('pod_id');
        $scope.cleardata('mlo_id');
        $scope.cleardata('service_id');
        $scope.cleardata('polIso_id');
        $scope.cleardata('podIso_id');
        $('#validFrom').val('');
        $scope.pol='';
        $scope.mlo='';
        $scope.pod='';
        $scope.service='';
        $('#validTo').val('');
    }
    $scope.searchObj=function(quotatMlo){
        
        $scope.obj={
                mlo: $scope.checkundefined($scope.mlo)?'':$scope.mlo.join(","),
                validFrom:$('#validFrom').val(),
                validTo:$('#validTo').val(),
                payer:$scope.payer,
                service:$scope.checkundefined($scope.service)?'':$scope.service.join(","),
                pol:$scope.checkundefined($scope.pol)?'':$scope.pol.join(","),
                pod:$scope.checkundefined($scope.pod)?'':$scope.pod.join(","),
                polIso:$scope.checkundefined($scope.polIso)?'':$scope.polIso.join(","),
                podIso:$scope.checkundefined($scope.podIso)?'':$scope.podIso.join(","),
                formcode:$('#form_code_id').val(),
                quotationType:$scope.quotatMlo.quotationType,               
                customerType:$scope.quotatMlo.customerType,
                servicehub:$scope.quotatMlo.servicehub
        }
      
        return $scope.obj;
        
    }
    $scope.onLatestRates=function(quotatMlo){
        $scope.obj= $scope.searchObj(quotatMlo);       
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="LatestRates"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.obj.filename="LatestRates"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/quotationForMlo/getMloQuotation', $scope.obj).success(function(data) {
            

            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    $scope.onSubmit=function(quotatMlo){
        $scope.obj= $scope.searchObj(quotatMlo);
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="QuotationForMlo"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.obj.filename="QuotationForMlo"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/quotationForMlo/getMloQuotationsubmit', $scope.obj).success(function(data) {
            

            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
                   
                  }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    $scope.onValidTodayRates=function(quotatMlo){
        $scope.obj= $scope.searchObj(quotatMlo);
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="ValidQuotesasonToday"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.obj.filename="ValidQuotesasonToday"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/quotationForMlo/getMloQuotationToday', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    
});

app.controller('QuotationUpdate', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
   $scope.searchObj=function(quotatMlo){
        
        $scope.obj={               
                validFrom:$('#validFrom').val(),
                validTo:$('#validTo').val(),               
        }
      
        return $scope.obj;
        
    }
   $('#validFromDate').datetimepicker({
       format : 'DD/MM/YYYY',  pickTime : false
   })
   $('#validToDate').datetimepicker({
       format : 'DD/MM/YYYY',  pickTime : false
   })
    $scope.excelexport=function(quotatMlo){
        $scope.obj= $scope.searchObj(quotatMlo);
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="ValidQuotesasonToday"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.obj.filename="ValidQuotesasonToday"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/quotationForMlo/getMloQuotationToday', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.btn-info').append('<div id="exportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
});
