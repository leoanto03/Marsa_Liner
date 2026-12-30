
app.controller('compdatewiselistCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.searchList = []; 
    $scope.bean = { fromDate:'', toDate : '', filePath: '',fileName:'' }
    
    $('#tdr_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tdr_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.companydatewiseReportBean = {
            company : '',
            invoiceType : '',
            fromDate :'',
            toDate :'',
                filePath:'',
                fileName:''
    }
    
    
    $scope.salesTypeList = [];
    $scope.salesType = function() {
        /* var data = {};
           data["id"] = "1";
           data["text"] = "Single Invoice";
           $scope.salesTypeList.push(data);*/
         
       var data = {};
       data["id"] = "1";
       data["text"] = "Purchase Invoice";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "2";
       data["text"] = "Purchase Credit note";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "3";
       data["text"] = "Voyage Provisional allocation";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "4";
       data["text"] = "Journal Voucher";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "5";
       data["text"] = "All";
       $scope.salesTypeList.push(data);
       
      /* var data = {};
       data["id"] = "5";
       data["text"] = "General Invoice";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "6";
       data["text"] = "Credit note";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "7";
       data["text"] = "Debit note";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "8";
       data["text"] = "PHC Invoice";
       $scope.salesTypeList.push(data);*/
       
   };
   $scope.salesType();
   
   $scope.companyList = [];
   $scope.getCompanyList = function() {
       $scope.rowCollection = [];
       var url = 'app/paymentInformation/getCompanyList';
       $http.get(url).success(function(data) {
           console.log(data);
               $scope.companyList = data;
               var defaultCompany = $scope.companyList.find(function(c) { return c.baseCompany == 1; });
               var foundItemDest = defaultCompany ? defaultCompany : $scope.companyList[0];
               if (foundItemDest) {
                   $scope.companydatewiseReportBean.company = foundItemDest.id;
               }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
   };
       $scope.getCompanyList();

        
       /* $scope.viewReport = function(){
            $scope.companydatewiseReportBean.fromDate = $('#fromDate').val();
            $scope.companydatewiseReportBean.toDate = $('#toDate').val();
            if($scope.bean.fromDate != null && $scope.bean.fromDate != '' && $scope.bean.toDate !=null && $scope.bean.toDate != ''){
                $http.post('app/sireport/viewSubmitReport', $scope.companydatewiseReportBean).success(function(datas) {
                        if (datas.listBean != null && datas.listBean.length > 0) {
                            $scope.searchList = datas.listBean; 
                        }
                       }).error(function(datas) {
                   });
            }else{
                if($scope.bean.toDate =='' || $scope.bean.fromDate == '')
                    logger.logError("Please select valid date range");
                else if($scope.bean.toDate =='' && $scope.bean.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }*/
        
     
        $scope.exportcompdateinvoicereport = function(companydatewiseReportBean) {
            $scope.companydatewiseReportBean.fromDate = $('#fromDate').val();
            $scope.companydatewiseReportBean.toDate = $('#toDate').val();
            if($scope.companydatewiseReportBean.fromDate != null && $scope.companydatewiseReportBean.fromDate != ''||$scope.companydatewiseReportBean.toDate !=null && $scope.companydatewiseReportBean.toDate != ''&&$scope.companydatewiseReportBean.company!=null||$scope.companydatewiseReportBean.company!='')
            {
                if($scope.companydatewiseReportBean.fromDate != null && $scope.companydatewiseReportBean.fromDate != '' && $scope.companydatewiseReportBean.toDate !=null && $scope.companydatewiseReportBean.toDate != ''&&$scope.companydatewiseReportBean.company!=null||$scope.companydatewiseReportBean.company!='')
                {

            $http.post('app/compdatereport/generateExcelReport', $scope.companydatewiseReportBean).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.companydatewiseReportBean.filePath="filePath/"+data.fileName;
                    $scope.companydatewiseReportBean.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportCompdate').simulateClick('click')},100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
                }else{
                    if($scope.companydatewiseReportBean.toDate !='' || $scope.companydatewiseReportBean.fromDate == ''){
                        logger.logError("Please select the FromDate  ");
                }else if($scope.companydatewiseReportBean.toDate =='' && $scope.companydatewiseReportBean.fromDate != ''){
                        logger.logError("Please select the ToDate  ");
                }
                }
                                    
            } else {
               
                    logger.logError("Please select the Company or Valid Date range");
                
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
    
    
    $scope.formreset = function() {
        $scope.bean.fromDate = $('#fromDate').val();
        $scope.bean.toDate = $('#toDate').val();
        $scope.companydatewiseReportBean.company ='';
        $scope.companydatewiseReportBean.invoiceType = '';
        
        
    }
            
 });
