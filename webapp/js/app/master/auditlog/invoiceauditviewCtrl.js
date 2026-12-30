'use strict';
app.controller('invoiceauditviewCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster,$stateParams) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.dynamicHederList = [];
    $scope.dynamicHederInvList = [];
    $scope.dynamicHederInvListWithi = [];
   var path = $location.url();
   var splitPath = path.split("/");

   var toDate = splitPath[splitPath.length - 1];
   var fromDate = splitPath[splitPath.length - 2];
 var voyage = splitPath[splitPath.length - 3];
 var vessel = splitPath[splitPath.length - 4];
 var methdName = splitPath[splitPath.length - 5];

      console.log("passed data")
            console.log(fromDate)
                      console.log(methdName)
   $scope.isReport=false;
   $scope.InvoiceAuditReport = {    
           voyage : '',
          vessel : '',
      }
   $scope.InvoiceAuditReport.vessel =  vessel;
   $scope.InvoiceAuditReport.voyage =  voyage;
   $scope.InvoiceAuditReport.fromDate =  fromDate;
   $scope.InvoiceAuditReport.toDate =  toDate;
  $scope.getReportDetails = function(methdName, auditName) {
       console.log("auditName");
       console.log(auditName);
       var tfromDate =  $scope.InvoiceAuditReport.fromDate;
       var fromDate= tfromDate.split('-').join('/')
       var ttoDate =  $scope.InvoiceAuditReport.toDate;
       var toDate= ttoDate.split('-').join('/');
        $http.post('app/invoiceaudit/generateReport/?pathName='+methdName + '&vessel=' + vessel + '&voyage=' + voyage + '&fromDate=' + fromDate+ '&toDate=' + toDate +  '&auditName=' + auditName ).success(function(result)
                   
{
               if (result.success) {
                   $scope.rowCollection=result.lTransContainerDetailsBean;
                   console.log("result");
                   console.log(result.lTransContainerDetailsBean);
                   }
           }).error(function(data) {
               console.log("data" + data);
           });
   };
   
   $scope.getMethodType=function(methdName){
       debugger
       console.log("methdName")
       switch(methdName){
    case "r1t" :
           var auditName = "Reefer Container is available in FLS but not Reefer Surcharge";
           $scope.dynamicHederList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['ir20','ir40','iri20','iri40'];
          $scope.getReportDetails(methdName, auditName);
           break;
      
       case "r2t" :
           var auditName = "Reefer Surcharge in Invoice but No Reefer Container ";
           $scope.dynamicHederList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['ir20','ir40','iri20','iri40'];
           $scope.getReportDetails(methdName, auditName);
           break;
      
       case "r3t" :
           var auditName = "OOG Container is available in + but no Slot Loss ";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.getReportDetails(methdName, auditName);
           $scope.isReport=true;
    
           break;
       case "r4t" :
           var auditName = "OOG Surcharge in Invoice but No OOG Container";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.dynamicHederInvList = ['oog20','oog40'];
           $scope.dynamicHederInvListWithi = ['ioog20','ioog40'];
           $scope.getReportDetails(methdName, auditName);
           break;
       case "r5t" :
           var auditName = "OOG Container is available in FLS but no OOG Surcharge ";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.dynamicHederInvList = ['oog20','oog40'];
           $scope.dynamicHederInvListWithi = ['ioog20','ioog40'];
           $scope.getReportDetails(methdName, auditName);
           break;
       case "r6t" :
           var auditName = "IMCO Container is available in FLS but not IMCO Surcharge";
           $scope.dynamicHederList = ['di20','di40','ri20','ri40','mi20','mi40','imco20','imco40'];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri40'];
        $scope.getReportDetails(methdName, auditName);
           break;
       case "r7t" : 
           var auditName = "IMCO Surcharge in Invoice but No IMCO Container";
           $scope.dynamicHederList = ['di20','di40','ri20','ri40','mi20','mi40','imco20','imco40'];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri40'];
        $scope.getReportDetails(methdName, auditName);
           break;

       case "r8t" :
           var auditName = "MI";
           $scope.dynamicHederList = ['di20','di40','ri20','ri40','mi20','mi40'];
           $scope.dynamicHederInvList = ['ri40'];
           $scope.dynamicHederInvListWithi = ['iri40'];
          $scope.getReportDetails(methdName, auditName);
           break;
       case "r9t" :
           var auditName = "Gear Charges in Invoice for all containers";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.dynamicHederInvList = ['oog20','oog40'];
           $scope.dynamicHederInvListWithi = ['ioog20','ioog40'];
       $scope.getReportDetails(methdName, auditName);
           break;
       case "r10t" :
           var auditName = "Gear Charges in Invoice but not loaded";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.dynamicHederInvList = ['oog20','oog40'];
           $scope.dynamicHederInvListWithi = ['ioog20','ioog40'];
      $scope.getReportDetails(methdName, auditName);
           break;
    
       case "r11t" :
           var auditName = "invoices for Gear Charges for other containers";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['d20','d40'];
           $scope.dynamicHederInvListWithi = ['id20','id40'];
             $scope.getReportDetails(methdName, auditName);
           break;
       case "r12t" :
           var auditName = "IMCO THC for all containers";
           $scope.dynamicHederList = ['di20','di40','ri20','ri40','mi20','mi40','imco20','imco40'];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri40'];
        $scope.getReportDetails(methdName, auditName);
           break;
       case "r13t" :
           var auditName = "Invoiced but not loaded";
           $scope.dynamicHederList = ['di20','di40','ri20','ri40','mi20','mi40','imco20','imco40'];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri40'];
          $scope.getReportDetails(methdName, auditName);
           break;
    
       case "r14t" :
           var auditName = "other containers invoices for IMCO THC";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['d20','d40'];
           $scope.dynamicHederInvListWithi = ['id20','id40'];
          $scope.getReportDetails(methdName, auditName);
           break;
              
       case "r15t" :
           var auditName = "OOG THC for all containers";
           $scope.dynamicHederList = ['oog20','oog40','oogsl'];
           $scope.dynamicHederInvList = ['oog20','oog40'];
           $scope.dynamicHederInvListWithi = ['ioog20','ioog40'];
          $scope.getReportDetails(methdName, auditName);
           break;
      
       case "r16t" :
           var auditName = "other containers invoices for OOG THC";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['d20','d40'];
           $scope.dynamicHederInvListWithi = ['id20','id40'];
      $scope.getReportDetails(methdName, auditName);
           break;
        
       case "r17t" :
           var auditName = "REEFER THC for all containers in UMQ-14";
           $scope.dynamicHederList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['ir20','ir40','iri20','iri40'];
           $scope.getReportDetails(methdName, auditName);
           break;
       case "r18t" :
           var auditName = "Refer thc invoices but not loaded";
           $scope.dynamicHederList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvList = ['r20','r40','ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['ir20','ir40','iri20','iri40'];
          $scope.getReportDetails(methdName, auditName);
           break;
       case "r19t" :
           var auditName = "other containers invoices for REFER THC";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['d20','d40','oog20'];
           $scope.dynamicHederInvListWithi = ['id20','id40','ioog20'];
          $scope.getReportDetails(methdName, auditName);
           break;
       
       case "r20t" :
           var auditName = "Refer Imco excess billed ";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri20'];
           $scope.getReportDetails(methdName, auditName);
           break;
           
       case "r21t" :
           var auditName = "Refer Imco not billed";
           $scope.dynamicHederList = [];
           $scope.dynamicHederInvList = ['ri20','ri40'];
           $scope.dynamicHederInvListWithi = ['iri20','iri20'];
           $scope.getReportDetails(methdName, auditName);
           break;
           
       case "r22t" :
           debugger
           var auditName = "Consolidated View";
          
           $scope.dynamicHederList = [ 'r20','r40','ri20', 'ri40', 'oog20','oog40','oogsl','di20','di40','mi20','mi40', 'imco20','imco40',
           'refer_r20', 'refer_r40','refer_ri20','refer_ri40','oog_oog20','oog_oog40', 'imco_ri20', 'imco_ri40', 'gear_oog20','gear_oog40',                              
           'imcothc_ri20', 'imcothc_ri40','oogthc_oog20', 'oogthc_oog40', 'referthc_r20', 'referthc_r40','referthc_ri20', 'referthc_ri40',
           'referimco_ri20', 'referimco_ri40', 'referthc_other', 'gear_other', 'imcothc_other', 'oogthc_other'];
           $scope.getReportDetails(methdName, auditName);
           break;  
       }
   
   };
   $scope.getMethodType(methdName);
   
   
   $scope.excel=function(){  
       if(methdName)
           {
   var objWholeData = {
               
               'lInvoiceAuditReportBean'  : $scope.rowCollection,
               'dynamicHederList'  : $scope.dynamicHederList,
               'dynamicHederInvList' :$scope.dynamicHederInvList,
               'dynamicHederInvListWithi':  $scope.dynamicHederInvListWithi,
               
          };   
   
           }
       
       console.log("whole data")
       console.log(objWholeData)
   
  //  $http.post("app/invoiceaudit/generateExcel/?pathName='+methdName",methdName).success(function(response) {
            $http.post("app/invoiceaudit/generateExcel",objWholeData).success(function(response) { 
             
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/InvoiceAuditReport.xlsx" download="InvoiceAuditReport.xlsx"></a>');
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
   
   
   $scope.cancel = function() {
       $state.go("app.master.invoiceauditlog.list");
   }
   
});