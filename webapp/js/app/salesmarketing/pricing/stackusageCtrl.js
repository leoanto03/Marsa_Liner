
app.filter('sumByKey', function () {
    return function (data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += isNaN(parseFloat(data[i][key]))?0:parseFloat(data[i][key]);
        }

        return sum;
    };
});
'use strict';
app.controller('stackusageaddCtrl', function($scope, $rootScope,$stateParams,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {
   
    
    $scope.stackusage={
            stackUsageId:'',
            mlo:'',
            m20:0,
            d20:0,
            r20:0,
            oog40:0,
            exvoyage:'',
            m40:0,
            d40:0,
            r40:0,
            ri20:0,
            nextvoyage:'',
            m45:0,
            d45:0,
            oog20:0,
            ri40:0,
            imco5140:0,
            imco5120:0,
            imco51_20:0,
            imco51_40:0,
            remarkspop : '',
    }
    
$scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.stackusage.mlo='';
            $('#mlo_id .selectivityId').click();
        }
      
       
    }

    $scope.mloList =[];
    $scope.dropdown=function(){
        $scope.edit=false;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        }); 
    }
    $scope.editdata=function(){
        $scope.id = $stateParams.stackusageId;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        $http.post('app/stackUsage/editStackUsage',$scope.id).success(function(datas) {
            $scope.stackusage = datas;
        }).error(function(data) {

        }); 
        }).error(function(data) {

        }); 
        
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.stackusageId;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdown();
        }
    }
    $scope.functiondata();
   
    
    $scope.cancel=function(){
        $location.path("/stackusage/list");   
    }
    $scope.submitupdate = function() {

        if (new validationService().checkFormValidity($scope.stackusageForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.stackusageForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
 
    
    $scope.save=function(){
        var myURL = 'app/stackUsage/add';
        $http({
            url : myURL,
            data : $scope.stackusage,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
    
          if(data.success){           
          
            logger.logSuccess("Stack Usage Added Successfully");
            $location.path("/stackusage/list"); 
 
          }else{
              logger.logSuccess("Unable to save Stack Usage");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });

    }
    
    $scope.update=function(){
        var myURL = 'app/stackUsage/update';
        $http({
            url : myURL,
            data : $scope.stackusage,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
    
          if(data.success){           
          
            logger.logSuccess("Stack Usage Updated Successfully");
            $location.path("/stackusage/list"); 
 
          }else{
              logger.logSuccess("Unable to update Stack Usage");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });

    }
    
    $scope.submit = function() {

        if (new validationService().checkFormValidity($scope.stackusageForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.stackusageForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
      
});
    
app.controller('stackusageCtrl', function($window,$scope, $rootScope,$state, $http, logger, $log, ngDialog, $modal,
        $location, $timeout, $filter, utilsService,validationService,toaster) {
    $scope.customerList = [];
    $scope.hideBreadcrumb = true;
    $scope.hideEditIcon=true;
    $scope.hideAddIcon=true;
    $scope.chkvoyage = true;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.currrotation=[];
    $scope.currvoyage=[];
    $scope.lcontainerDetail=[];
    
    $http.get('app/operations/arrivalreport/vesselarrlist').success(function(data) {        
        $scope.userId= data.userId;        
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.add=function(){
        $location.path("/stackusage/add");   
    }
    $scope.requestForReversal=function(stackusageid){
        $scope.stackusageid=stackusageid;
        ngDialog.open({
            template : 'requestforreversalpopoup',
            scope : $scope
        });
    }
    
    $scope.requestForCA=function(stackUsageIdprm){
                $state.go('app.salesmarketing.pricing.stackusageCA',({ 'stackUsageIdsp': stackUsageIdprm,'stackCAMtdsp': 'CR' }));
    }
    
    $scope.approveCA=function(stackUsageIdprm){
        $state.go('app.salesmarketing.pricing.stackusageCA',({ 'stackUsageIdsp': stackUsageIdprm,'stackCAMtdsp': 'CRA' }));
    }
    
    $scope.checkreasonconfirm=function(reason){
        if(reason!='' && reason!=undefined && reason!=null){
    $http.get('app/stackUsage/stackusagereverse?stackusageId='+$scope.stackusageid+'&reason='+reason).success(function(datas) {
        logger.logSuccess(datas.message);
        ngDialog.close();
     }).error(function(data) {

     }); 
        }else{
            logger.logError("Please enter Reason for Request for Reversal");
        }
    }
    $scope.findContainer=function(stackUsageId,invoiceno){
       /* debugger
        if(invoiceno!=null && invoiceno!=undefined && invoiceno!=''){
            logger.logError("Invoice already generated for stack. System not allow to update current voyage details!");
        }else{*/
            
        $scope.master.selectMaster=false;
        $http.post('app/stackUsage/getContainerDetails',stackUsageId).success(function(data) {
            
                $scope.lcontainerDetail = data.lStackUsageBean; 
                $scope.exceldownload =   data.lStackUsageBean;

                
                ngDialog.open({
                    template : 'findcontainerstackusage',
                    scope : $scope
                });
            
           
        });
        
        /*}*/
        
    }
    $scope.printCNDiv = function(invoiceno) {
           console.log("print invoice")     
             var url = 'app/generalinvoice/print?invoiceNo=' +invoiceno+'&chkvoyage='+$scope.chkvoyage; 
            var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
           }
 
    
    /*$scope.findContainer1=function(stackUsageId,invoiceno){
         debugger
         if(invoiceno!=null && invoiceno!=undefined && invoiceno!=''){
             logger.logError("Invoice already generated for stack. System not allow to update current voyage details!");
         }else{
             
         $scope.master.selectMaster=false;
         $scope.stackUsageIddelete= stackUsageId;
         $http.post('app/stackUsage/getContainerDetailsdelete',stackUsageId).success(function(data) {
             
                 $scope.lcontainerDetail = data.lStackUsageBean; 
                 $scope.exceldownload =   data.lStackUsageBean;

                 

                 ngDialog.open({
                     template : 'findcontainerdeletestackusage',
                     scope : $scope
                 });
             
            
         });
         
         }
         
     }*/
   $scope.editCurrvoyage=function(stackUsageId){
        
        $http.post('app/stackUsage/editCurrvoyage',stackUsageId).success(function(data) {
            
                $scope.lcontainerDetail = data.lStackUsageBean; 
              //  $rootScope.len =data.lStackUsageBean.length;
                
                ngDialog.open({
                    template : 'changestackusageDetails',
                    scope : $scope
                });
            
           
        });
    }
   $rootScope.len = '';
   $rootScope.array1 = [];
   $scope.master = 
       {
           selectMaster: false
       };
$scope.selectAll = function () {
var len = $scope.lcontainerDetail.length;

var arr= $rootScope.array1;
if ($scope.master.selectMaster) {
for (var i = 0; i < len; i++) {
 $scope.lcontainerDetail[i].select = true;
}

} else {
for (var i = 0; i < len; i++) {
 $scope.lcontainerDetail[i].select = false;
}
}

};

$scope.checkselectAll=function(){
    var obj = $filter('filter')($scope.lcontainerDetail, {
        select : true
    });
    if(obj==undefined || obj.length!=$scope.lcontainerDetail.length){
        $scope.master.selectMaster=false;
    }else if(obj.length==$scope.lcontainerDetail.length){
        $scope.master.selectMaster=true;
    }
}
   $scope.updatecontainer=function(currrotation,currvoyage){
       
       
       if(currrotation==undefined || currrotation =='' || currrotation==null){
           logger.logError("Please select Load rotation");
       }else if(currvoyage==undefined || currvoyage =='' || currvoyage==null){
           logger.logError("Please select Load voyage");
       }else{
           var obj = $filter('filter')($scope.lcontainerDetail, {
               select : true
           });
           
           if(obj==undefined || obj.length==0){
               logger.logError("Please select atleast one container to change the load details");
           }else{
               $scope.con={
                       list:obj,
                       currrotation:currrotation,
                       currvoyage :currvoyage
                       
               }
               $http.post('app/stackUsage/updateconLoad',$scope.con).success(function(data) {
                   if (data.success == true) {
                       
                       logger.logSuccess("Updated  load voyage and rotation in T/S Discharge Load");                       
                       ngDialog.close();
                       $state.reload();
                      
                       }
               });
           }
           
          
       }
   }
   $rootScope.uploadFile = function(element) {
       $scope.excelfile = element.files[0];
   }
   $rootScope.uploadcontainer = function() {
       ngDialog.close();
       var excelfile = $scope.excelfile;
       var fileExtension = excelfile.name;
       var fName = [];
       fName = fileExtension.split(".");
       console.log("Inside UPLOAD");
       console.log($scope.lcontainerDetail);
     $scope.stackuse=  $scope.lcontainerDetail;
       debugger;
    $scope.stackusage = $scope.lcontainerDetail[0].stackUsageId;

    var stackid =  $scope.stackusage;
       for (var i = 0; i < fName.length; i++) {
           if (fName[i] == "xls" || fName[i] == "xlsx") {
               var frmData = new FormData();
               frmData.append("file", excelfile);
               frmData.append("stackid", stackid);
               $.ajax({
                   type : "POST",
                   url : "app/stackUsage/uploadfile",
                   data : frmData,
                   contentType : false,
                   processData : false,
                   success : function(result) {
                       if (result.success) {
                           logger.logSuccess(result.message);
                          

                       } else {
                           logger.logError(result.message);
                       }

                   }

               });
           }

       }
   }
    $scope.closeDialog = function() {
//        
//        var obj = $filter('filter')($scope.lcontainerDetail, {
//            select : false
//        });
        
        $scope.master.selectMaster=false;
        ngDialog.close();
        
    };
    $scope.save=function(){
        $scope.lcontainerDetail[0].sailingdt=$('#dataOfIssue').val();
        $scope.data={
                lStackUsageBean:$scope.lcontainerDetail
        }
  $http.post('app/stackUsage/updateCurrDetails',$scope.data).success(function(data) {
            
            if (data.success == true) {
               
            logger.logSuccess("Updated  voyage and rotation number in T/S Discharge Load");
            $state.reload();
            ngDialog.close();
           
            }

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.typeList=[];
    
    $scope.gettypes = function() {

        var data = {};
        data["id"] = "ALL";
        data["text"] = "ALL";
        $scope.typeList.push(data);
        data = {};
        data["id"] = "INVOICE";
        data["text"] = "INVOICED";
        $scope.typeList.push(data);
        data = {};
        data["id"] = "NON INVOICE";
        data["text"] = "NON INVOICED";
        $scope.typeList.push(data);
       
        
    }
    $scope.gettypes();
    $scope.portList =[];
    $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;
    }).error(function(data) {

    });
    
    $http.get('app/Quotation/getPayer').success(function(datas) {
        $scope.payerList = datas;

    }).error(function(data) {

    });
    
    $scope.approval='N';
    $scope.approvalReversal='N';
    $scope.stackusage={
            customer:'',
            pol:'',
            fromDate:'',
            pod:'',
            toDate:'',
            type:'',
            loadrotationno:'',
            rotationNo:'',
            payer:'',
            remarkspop: '',
    }

    $scope.resetData=function(){
        $scope.approval='N';
        $scope.approvalReversal='N';
        $scope.stackusage={
                customer:'',
                pol:'',
                fromDate:'',
                pod:'',
                toDate:'',
                type:'',
                loadrotationno:'',
                rotationNo:'',
                payer:'',
                remarkspop: '',
        }
        $scope.stackCostlist();
    }
    $scope.approved=function(){
       
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        
        $scope.data={
                lStackUsageBean:obj
        }
  $http.post('app/stackUsage/approveDetails',$scope.data).success(function(data) {
            
            if (data.success == true) {
               
            logger.logSuccess("Approved stack usage successfully");
            $state.reload();
            ngDialog.close();
           
            }
            else{   
                logger.logError("The Stack Usage related containers are not avaialble in the Container Moves. Unable to Approve");  
            }

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.approvedfullRevesal=function(){
        
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        
        $scope.data={
                lStackUsageBean:obj
        }
        $http.post('app/stackUsage/reverseapproveDetails',$scope.data).success(function(data) {
            
            if (data.success == true) {
               
            logger.logSuccess("Requested for reversal Approved successfully");
            $state.reload();
            ngDialog.close();
           
            }

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.approvesearch=function(){
        console.log($scope.stackusage);
        $scope.approval='Y';
        $scope.approvalReversal='N';
        $scope.stackusage.type='NON INVOICE';
        $scope.stackusage.approval='Y';
        $scope.rowCollection =[];
        $http.post('app/stackUsage/search',$scope.stackusage).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackUsageBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lStackUsageBean);
               
            }

            if ($scope.rowCollection.length == 0) {
                $scope.showEmptyLabel = true;

            }
            /*angular.forEach($scope.rowCollection, function(bean, idx) {
                bean.select=true;
            });*/
            $scope.stackusage.type='';
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.autoapproval=function(){
        $http.post('app/stackUsage/autoapproval').success(function(data) {
            if(data.success==true){
                logger.logSuccess("Approval Process Completed");    
            }else{
                logger.logError("Error Please Try Again");
                if(data.message != null || data.message!=undefined || data.message!=""){
                    logger.logError(data.message);
                    $("#alertExport").bind('click', function() {

                    });
                    $('#alertExport').simulateClick('click');
                }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    //TGX START//
    $scope.tgxdiscr=function(){
        $http.post('app/stackUsage/tgxdiscr').success(function(data) {
            if(data.success==true){
                logger.logSuccess("Approval Process Completed");    
            }else{
                logger.logError("Downloaded TGX Stack Discrepancy Report.");
                if(data.message != null || data.message!=undefined || data.message!=""){
                    logger.logError(data.message);
                    $("#alertExportt").bind('click', function() {

                    });
                    $('#alertExportt').simulateClick('click');
                }
            }
        }).error(function(data) {
            logger.logError("Downloaded TGX Stack Discrepancy Report..");
        });
    }
    
    //TGX END//
    
    //TASS START//
    $scope.tgxdiscr=function(){
        $http.post('app/stackUsage/tassdiscr').success(function(data) {
            if(data.success==true){
                logger.logSuccess("Approval Process Completed");    
            }else{
                logger.logError("Downloaded TASS Stack Discrepancy Report.");
                if(data.message != null || data.message!=undefined || data.message!=""){
                    logger.logError(data.message);
                    $("#alertExportt").bind('click', function() {

                    });
                    $('#alertExportt').simulateClick('click');
                }
            }
        }).error(function(data) {
            logger.logError("Downloaded TASS Stack Discrepancy Report..");
        });
    }
    
    //TASS END//
    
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
    
    $scope.approveReversal=function(){
        console.log($scope.stackusage);
        $scope.approvalReversal='Y'; 
        $scope.approval='N';
        $scope.stackusage.type='INVOICE';
        $scope.stackusage.requestforApproval='Y';
        $scope.rowCollection =[];
        $http.post('app/stackUsage/search',$scope.stackusage).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackUsageBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lStackUsageBean);
               
            }

            if ($scope.rowCollection.length == 0) {
                $scope.showEmptyLabel = true;

            }
        
            $scope.stackusage.type='';
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.bulkDelete=function(){
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        
        $scope.data={
                lStackUsageBean:obj
        }
        if(obj!=undefined && obj.length>0){
      
        $http.post('app/stackUsage/bulkDelete',$scope.data).success(function(data) {
             if (data) {
                logger.logSuccess("Stack Usage deleted successfully");
                $state.reload();
            } else {
                logger.logError("Error in Delete Stack Purchase");

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }else{
            logger.logError("Please select atleast one record to delete");
        }
    }
    
    $scope.stackUsagePopupnew=
    {
       
            remarkspop:'',     
           
    }
    
    
    $scope.reflist =[];
    $http.get('app/stackUsage/getRefList').success(function(datas) {
        $scope.reflist = datas;
    }).error(function(data) {

    });
    
    $scope.deleteContainer=function(){
        $scope.tmpList =[];
         $scope.value = $scope.stackuse = $scope.lcontainerDetail ;
        debugger;
        $scope.stackusage = $scope.lcontainerDetail[0].stackUsageId;

       
            
        
        for(var i=0; i< $scope.value.length;  i++){
            if($scope.value[i].select == true){
                $scope.tmpList.push($scope.value[i]);
            }
        }
          
         $scope.tmpList;
         if($scope.tmpList.length > 0){
             

             ngDialog.open({
                 template : 'findcontainerdeletestackusage',
                 scope : $scope
             });
         
        
        /*$http.post('app/stackUsage/deleteContainerPopUp', $scope.tmpList).success(function(data) {
             if (data.success) {
                logger.logSuccess(data.message);
                $state.reload();
             } else {
                logger.logError(data.message);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
    }
        else{
            logger.logError("Please select atleast one record to delete");
        }
    }
    
    
$scope.deleteRowpop=function(stackUsageId,containerNo,rotationNo,remarkspop){
        
        for(var i=0; i< $scope.tmpList.length;  i++){
            $scope.tmpList[i].remarkspop =remarkspop;
            
        }
        
  
        if($scope.tmpList.length > 0){
          if(remarkspop!='' && remarkspop!=undefined && remarkspop!=null){
            $http.post('app/stackUsage/deleteContainerPopUp', $scope.tmpList).success(function(data) {
                if (data.success) {
                   logger.logSuccess(data.message);
                   $state.reload();
                } else {
                   logger.logError(data.message);

               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
    
        }else{
            logger.logError("Please Enter Remarks");
        }

   }
        
       else{
           logger.logError("Please select atleast one record to delete");
       }
   }


    $scope.download=function(){
        console.log("Inside Download");
        console.log($scope.lcontainerDetail);
      $scope.stackuse=  $scope.lcontainerDetail;
        debugger;
// var obj = $filter('filter')($scope.lcontainerDetail,{ stackUsageId : $scope.stackusage })[0];
     $scope.stackusage = $scope.lcontainerDetail[0].stackUsageId;
//        
//        var objWholeData={
//                'lStackUsageBean':$scope.exceldownload
//        }
     var url = 'app/stackUsage/generateExcel?stackUsageId=' + $scope.stackusage;

     $http.get(url).success(function(response) {
         $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/StackUsage.xlsx" download="StackUsage.xlsx"></a>');
         $("#tbExcelExport").bind('click', function() {
         });
         $('#tbExcelExport').simulateClick('click');

  }).error(function(result) {
      logger.logError("Error Please Try Again");
  });
                $.fn.simulateClick = function() {   return this.each(function() {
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
    
    $scope.upload=function(){
        console.log("Inside Upload");
        console.log($scope.lcontainerDetail);
      $scope.stackuse=  $scope.lcontainerDetail;
        debugger;
     $scope.stackusage = $scope.lcontainerDetail[0].stackUsageId;
         ngDialog.open({
             template : 'containerfileupload',
             scope : $scope,
             className : 'ngdialog-theme-plain',
             showClose : false,
             closeByDocument : false,
             closeByEscape : false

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
        
              
       
    $scope.search=function(){
        console.log($scope.stackusage);
        $scope.rowCollection =[];
        $scope.approval='N';
        $scope.approvalReversal='N';
        $scope.stackusage.approval='';
        $http.post('app/stackUsage/search',$scope.stackusage).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackUsageBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lStackUsageBean);
                
            }

            if ($scope.rowCollection.length == 0) {
                $scope.showEmptyLabel = true;

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.stackCostlist = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.vesselList = []; 

        var url = 'app/stackUsage/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;

        $http.get(url).success(function(data) {
            console.log("data to display list")
            console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackUsageBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lStackUsageBean);
                
            }

            if ($scope.rowCollection.length == 0) {
                $scope.showEmptyLabel = true;

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.stackCostlist();
    
 var StackUsageBean =
    {
       toDate: '',
       customer: '',
       quantity: '',
       stackUsageId: '',
       fromDate: '',
       isEdit : false, 

   }
   /* $http.get('app/stackUsage/getCustomerList').success(function(datas) {
        $scope.customerList = datas.lcustomerlist;
        
        console.log("cus list");
        console.log( $scope.customerList);
        
    
        }).error(function(datas) {
    });*/
 $http.get('app/Quotation/getMloMaster').success(function(datas) {
     $scope.customerList = datas.lQuotationBean;
 }).error(function(datas) {
 });

 $scope.deleteRow = function(stackUsageId) {
     var checkval = confirm(stackUsageId + " - The Stack Usage related all containers will be deleted in TDL");
     if(checkval){
     ngDialog.openConfirm().then(function() {
         debugger
         var url = 'app/stackUsage/delete?stackUsageId=' + stackUsageId;
         $http.get(url).success(function(result) {
             
             console.log("inside delete");
             console.log(result);
             if (result) {
                 logger.logSuccess("Stack Usage deleted successfully");
                 $state.reload();
             } else {
                 logger.logError("Cannot be deleted. Assigned booking exists.");

             }

         }).error(function(result) {
             logger.logError("Error Please Try Again");

         })
     }, function(reason) {
         console.log('Modal promise rejected. Reason: ', reason);
     });
     

     }

 }


 
 
 $scope.StackUsageBean =
 {
    toDate: '',
    customer: '',
    quantity : '',
    stackUsageId: '',
    fromDate: '',
    isEdit : false,

}
 
 $scope.editStockList = function(stackUsageId) {
     

     
     $http.post('app/stackUsage/editCurrvoyage',stackUsageId).success(function(data) {
         
             $scope.lcontainerDetail = data.lStackUsageBean; 
             
             $timeout(function() {
                 $('#datetimepicker1').datetimepicker({
                     format : 'DD/MM/YYYY',
                     pickTime: false
                 });
                 }, 500);
             
             ngDialog.open({
                 template : 'changestackusageDetails',
                 scope : $scope
             });
         
        
     });
 
    // $location.path("/stackusage/edit/"+stackUsageId);   

 }
 
 
 
 
 //suresh worked area
 $scope.uploadall=function(){
      ngDialog.open({
          template : 'containerfileuploadall',
          scope : $scope,
          className : 'ngdialog-theme-plain',
          showClose : false,
          closeByDocument : false,
          closeByEscape : false

      });
 }
 
 $scope.closeThisDialogall=function(){
     ngDialog.close();
 }
 
 
 
         $scope.downloadall=function(){
             console.log("Inside Download");
             console.log($scope.rowCollection);
           $scope.stackuse=  $scope.rowCollection;
             
        
          $scope.stackusage = $scope.rowCollection[0].stackUsageId;
        
          var url = 'app/stackUsage/generateExcel?stackUsageId=' + $scope.stackusage;
        
          $http.get(url).success(function(response) {
              $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/StackUsage.xlsx" download="StackUsage.xlsx"></a>');
          $("#tbExcelExport").bind('click', function() {
          });
          $('#tbExcelExport').simulateClick('click');
        
        }).error(function(result) {
           logger.logError("Error Please Try Again");
        });
          
                     $.fn.simulateClick = function() {   return this.each(function() {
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
         
         
         $rootScope.uploadFileall = function(element) {
             $scope.excelfile = element.files[0];
         }
         $rootScope.uploadcontainerall = function() {
             ngDialog.close();
             var excelfile = $scope.excelfile;
             var fileExtension = excelfile.name;
             var fName = [];
             fName = fileExtension.split(".");

          
             for (var i = 0; i < fName.length; i++) {
                 if (fName[i] == "xls" || fName[i] == "xlsx") {
                     var frmData = new FormData();
                     frmData.append("file", excelfile);                    
                     $.ajax({
                         type : "POST",
                         url : "app/stackUsage/uploadlistfile",
                         data : frmData,
                         contentType : false,
                         processData : false,
                         success : function(result) {
                             if (result.success) {
                                 logger.logSuccess(result.message);
                                

                             } else {
                                 logger.logError(result.message);
                             }

                         }

                     });
                 }

             }
         }
//suresh worked area 
       

});
app.controller('stackcloseCtrl', function($scope, $rootScope,$stateParams,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {
    $scope.hideBreadcrumb = true;
    $scope.hideEditIcon=true;
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.invoiceType='';
    
    $scope.invoiceTypeList=[];
    $scope.getInvoiceType = function() {
        var data = {};
        data["id"] = "TO BE INVOICED";
        data["text"] = "To be invoiced";
        $scope.invoiceTypeList.push(data);    
        data = {};
        data["id"] = "NOT TO BE INVOICED";
        data["text"] = "Not to be Invoiced";
        $scope.invoiceTypeList.push(data);         
       
    }
    
    $scope.close=function(){
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        
        if (obj == undefined || obj.length==0) {
            logger.logError("Please Select atleast one entry to close");
            return  false;

        }
        
        angular.forEach(obj, function(bean, idx) {
            bean.stackclose=$scope.invoiceType;
        });
        $scope.data={
                lStackUsageBean:obj
        }
        $http.post('app/stackUsage/closestack',$scope.data).success(function(data) {
            
            if (data.success == true) {
               
            logger.logSuccess("Closed Successfully");
            $state.reload();
            }

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    $scope.getInvoiceType();
    $scope.invoiceType='TO BE INVOICED';
    $scope.stackusage={
            customer:'',
            pol:'',
            fromDate:'',
            pod:'',
            toDate:'',
            type:'NON INVOICE',
            rotationNo:''
    }    
     
    $scope.rowCollection =[];
    $http.post('app/stackUsage/search',$scope.stackusage).success(function(data) {
       
        if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackUsageBean)) {
            $scope.rowCollection = $scope.rowCollection.concat(data.lStackUsageBean);
            
        }

        if ($scope.rowCollection.length == 0) {
            $scope.showEmptyLabel = true;

        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });


});

