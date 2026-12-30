//invoiceList.js
'use strict';
app.controller('invoiceListController', function($scope, $rootScope, $http, $location, logger, utilsService,$state,$window,sharedProperties) {

    $scope.displayCollection=[];
    $scope.rowCollection=[];
    $scope.showEmptyLabel=false;
    $scope.selection = [];
    $scope.listdata = [];
    $scope.listOfOptions = ['Both', 'USD', 'Local'];
    $scope.invoiceGenerateData={
            invoiceNo :'',
            MLO :'',
            Payer :'',
            POL :'',
            POD :'',
            Slot :'',
            BlNo : '',
            QuotNo : '',
            SailDate : '',
            Transhpmnt : '',
            Remarks : '',
            Actions :'',
            vesselCode : '',
            voyageId : '',
       };

    $scope.getList=function(){

        var url1='invoiceGenerate/showList';

        $http({
            method : 'post',
            url : url1,

        }).success(function(data)
                {
            console.log(data);
            // if (data.success == true && !utilsService.isUndefinedOrNull(data.lBunkerRequest))
                  //   {
           
                      $scope.rowCollection = $scope.rowCollection.concat(data.invoceList);
                      console.log($scope.rowCollection);
                      console.log( data.invoceList[0]);
                        //$scope.FetchingValues1(sharedProperties.getObject());
                     //   }

                    $scope.showEmptyLabel=$scope.rowCollection.length==0?true:false;
                    console.log($scope.showEmptyLabel);
                }).error(function(data){

                    logger.logError("Please Try Again");
                });


    }


    $scope.getList();

   // $scope.FetchingValues1 = function(data) {
   $scope.invoiceGenerateData.vesselCode = $location.search().vesselCode;
   $scope.invoiceGenerateData.voyageId = $location.search().voyageId;

//        }

 /*   $scope.print=function(data){
        for(var i=0;i<data.length;i++)
            {
        if(data[i].checkalt)
            {
        var url='invoiceGenerate/print?invoiceno='data[i].invoiceNumber;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
            }
            }
    }*/
   
/*   $scope.clickInvoiceFunction = function(printinvoicevalue) {
      var printSelect= $( "#printselect option:selected" ).text();
       $scope.printInvoice(printinvoicevalue,printSelect);
   }*/
   
   /*   $scope.printInvoice = function(textValue,printSelect) {
   if (utilsService.isUndefinedOrNull(textValue)) {
   logger.logError("Please Enter Invoice Number");
} else {

   var url = 'app/invoice/print?invoiceno=' + textValue;
   var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
   wnd.print();
}

};*/
   
   $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
       $scope.printInvoice(printinvoicevalue, selection, index);
   }
   
   $scope.printInvoice = function(printinvoicevalue, selection, index) {
           var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
           var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
           wnd.print();
      
   };
   

   
   
   
    $scope.bulkMail=function(data){
        
    }
    
});