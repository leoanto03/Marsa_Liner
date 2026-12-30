
app.controller('collectionforcastlistCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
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
    $scope.customerList = [];
    $scope.collectionforecast = {
            company : '',
            sortBy : '',
            fromDate :'',
            toDate :'',
                filePath:'',
                fileName:'',
                    customer : '',
                    lcustomer : []
    }
    
    $scope.view1=false;
    $scope.salesTypeList = [];
    $scope.salesType = function() {
      
         
       var data = {};
       data["id"] = "1";
       data["text"] = "Customer";
       $scope.salesTypeList.push(data);
       
       var data = {};
       data["id"] = "2";
       data["text"] = "Amount";
       $scope.salesTypeList.push(data);
       
      
       
   };
   $scope.salesType();
   
   
   $http.get('app/collectionforecast/getCustomer').success(function(data) {
       console.log("Cust")
       console.log(data)
       $scope.customerList = data;

       $timeout(function() { // You might need this timeout to be sure its
           // run after DOM render.
           $("#customer").multiselect({
               maxHeight : 200,
               includeSelectAllOption : true,
               selectAllText : 'Select All',
               enableFiltering : true,
               enableCaseInsensitiveFiltering : true,
               filterPlaceholder : 'Search',
               onChange : function(element, checked) {
                   console.log(element);
                   var ct = "";
                   if ($scope.customerList.length > 0) {
                       console.log($scope.collectionforecast.lcustomer);
                       $scope.collectionforecast.customer = '';
                       angular.forEach($scope.collectionforecast.lcustomer, function(item, key) {
                           console.log("customer")
                           console.log(item);
                           if (ct == "") {
                               ct = item.id;
                           } else {
                               ct += "," + item.id;
                           }
                           $scope.collectionforecast.customer = ct;
                           console.log(" customer selected")
                           console.log($scope.collectionforecast.customer)
                       });
                   }

                   else {
                       $scope.customerList = [];
                       $scope.customerList = 'Select';
                   }
               }
           });
           $("#customer").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
       }, 2, false);

   }).error(function(data) {

   });
   
  

        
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
        
       /*$scope.view = function(){
           // $scope.unfinised.closeDate = $filter('date')($('#closeDate').val(), 'MM/dd/yyyy 23:59');
           // if ($scope.unfinised.closeDate != null && $scope.unfinised.closeDate != '' && $scope.unfinised.closeDate != undefined) {
                $http.post('app/unfinisedvoyagereport/viewReport', $scope.unfinised).success(function(datas) {
                        if (datas.listBean != null && datas.listBean.length > 0) {
                            $scope.searchList = datas.listBean; 
                            $scope.costList = datas.costBean; 
                            $scope.view=true;
                        }
                       }).error(function(datas) {
                           logger.logError("Error Please Try Again");
                   });
           // }else {
          //      logger.logError("Please select the ClosingDate");
          //  }
        }*/
       
       $scope.$watch('collectionforecast.lcustomer', function(newValue, oldValue) {
           console.log(newValue);
           var id="";
           var j;
           $scope.view1=false;
           $scope.sample = newValue;
           $scope.nameList =[];
           $scope.List=[];
           for(j=0;j<$scope.sample.length;j++)
               {
               
                   id=$scope.sample[j].id;
                   $scope.nameList.push(id);
                   $scope.List.push(id);
                   
               
               }
           
       
           console.log($scope.List);
           console.log($scope.nameList);
       });
       
       $scope.view=function(collectionforecast)
       {   
           $scope.collectionforecast.fromDate = $('#fromDate').val();
           $scope.collectionforecast.cusList=$scope.List;
           if($scope.collectionforecast.cusList.length>0)
               {
               if($scope.collectionforecast.fromDate != '' && $scope.collectionforecast.fromDate != null){
                   $http.post('app/collectionforecast/getCollectionForeCast', $scope.collectionforecast).success(function(data) {
                  $scope.nameList=data.customerList;
                  $scope.collectionForeCastList=data.list;
                  $scope.totalList=data.totalAmt;
                 $scope.view1=true;
                  $scope.isCollectionForeCastList= true;
                  
                  console.log(data);
                      
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
               }
               else{
                   logger.logError(" Please Select Date");
               }
               }else{
                   logger.logError(" Please Select Customer");
               }
           
       }
     
        /*$scope.exportcompdateinvoicereport = function(companydatewiseReportBean) {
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
    }*/
       
       $scope.exportExcel=function(collectionforecast)
       {
           $scope.collectionforecast.fromDate = $('#fromDate').val();
           debugger;
           $scope.collectionforecast.cusList=$scope.List;
           if($scope.collectionforecast.cusList.length>0)
          {
               if($scope.collectionforecast.fromDate != '' && $scope.collectionforecast.fromDate != null){
               $http.post('app/collectionforecast/collectionforecastExcel',  $scope.collectionforecast).success(function(data) {
                   if(data.success == true){
                       logger.logSuccess("Report Exported successfully!");
                       $scope.collectionforecast.filePath="filePath/"+data.fileName;
                       $scope.collectionforecast.fileName=data.fileName;
                       $timeout(function(){ $('#excelExportCompdate').simulateClick('click')},100);
                   }else{
                       logger.logError("Failed to export");
                   }
                   
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
               }
               else{
                   logger.logError(" Please Select Date");
               }
          }else{
               logger.logError(" Please Select Customer");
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
    
       $scope.getAmount = function(index,date){
           $scope.collectionforecast.custname=$scope.nameList[index];
           $scope.collectionforecast.date =date;
           $http.post('app/collectionforecast/getPopupDtls',$scope.collectionforecast).success(function(data) {
                   $scope.InvoiceList=data.soaCustBean;
                   ngDialog.open({
                       template : 'fileGenModal',
                       scope :$scope
                   });
                
       })
       }
    
       $scope.genCancel=function(){
           ngDialog.close();
       }
       
       
    $scope.formreset = function() {
        $scope.collectionforecast.fromDate = $('#fromDate').val('');
        $scope.collectionforecast.fromDate ='';
        $scope.collectionforecast.sortBy ='';
      
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#customer").multiselect("refresh");
            $("#customer").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var ct = "";
                    if ($scope.customerList.length > 0) {
                        console.log($scope.collectionforecast.lcustomer);
                        $scope.collectionforecast.customer = '';
                        angular.forEach($scope.collectionforecast.lcustomer, function(item, key) {
                            console.log("customer")
                            console.log(item);
                            if (ct == "") {
                                ct = item.id;
                            } else {
                                ct += "," + item.id;
                            }
                            $scope.collectionforecast.customer = ct;
                            console.log(" customer selected")
                            console.log($scope.collectionforecast.customer)
                        });
                    }

                    else {
                        $scope.customerList = [];
                        $scope.customerList = 'Select';
                    }
                }
            });
            $("#customer").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
        
    }
            
 });
