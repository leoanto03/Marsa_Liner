

app.controller('bookingDraftListCtrl', function($scope, $rootScope,$stateParams, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.hideDownloadIcon= true;
    
    $scope.fromToPurInvList=[];
    $scope.bulkPurInvoice = {
            fromPurInvoiceNo:'',
            toPurInvoiceNo:''
    }
    
	$scope.booking = {
    		
            customer : '',
            voyage  : '',
            vessel  : '',
            pol : '',
            pod:'',
            bookingNo:'',
            status : '',
            blStatus : '',
            invoiceStatus : '',
            checked:'',
            cancelValue:'',
            
            	fromDate:''	,
            	toDate:''
        };
	 $scope.invoicetypeList=[
		 
		 {
		 
	 		id:'EDI Invoice',
	 		text:'EDI Invoice'
	 	},
	 	{
	 		id:'Feeder Invoice',
	 		text:'Feeder Invoice'
	 	},
	 	{
	 		id:'Port Invoice',
	 		text:'Port Invoice'
	 	},
	 	
	 	] 
		
	$scope.editBookingDraft = function(bookingNo,croStatus,blStatus,cancelValue ) {
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}else{
		$location.url($stateParams.tenantid+'/booking/draftadd?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
	}
	

    $scope.viewpindraft = function(purchaseInvoiceNo,index) {
    	;
        $scope.isAdd  = false;
        $location.path($stateParams.tenantid+"/invoice/feederinvoice/feederinvoiceView/"+purchaseInvoiceNo);
    };
    $scope.purchaseInvoiceData = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            supplier :'',
            partyInvoiceNo :'',
            partyInvoiceDate :'',
            purchaseNo :'',
            dueDate :'',
            currency :'',
            exgRate :'',
            amountLocal :'',
            amountUSD :'',
            company :'',
            description :'',
            type:'',
            purInvDetail : [],
            detailArr:[],
            edit : false,
            invoicetype:''
            
         };
    
     
    

	 
	$scope.getBookingList = function() {
		if($scope.booking.checked==true){
			$scope.checked1=true;
			$http.post($stateParams.tenantid+'/app/booking/draftList',$scope.booking ).success(function(data) {
				
				for(var i =0;i<data.list.length;i++){
		        	 if(data.list[i].bookingDate != null){
		             var dateSplitted = data.list[i].bookingDate.split(" ");
		             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
		             var  ms = Date.parse(dateSplitted1);
//		             console.log(dateSplitted +" : " +ms)
		             data.list[i].bookingDate1=ms;
//		             data.thirdPartyVoyageList[i].schStartDate = new Date(dateSplitted1);
		        	 }
		         }
				
				$scope.rowCollection = data.list;
			});
		}else{
			$http.post($stateParams.tenantid+'/app/booking/draftList',$scope.booking ).success(function(data) {
				
				
				for(var i =0;i<data.list.length;i++){
		        	 if(data.list[i].bookingDate != null){
		             var dateSplitted = data.list[i].bookingDate.split(" ");
		             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
		             var  ms = Date.parse(dateSplitted1);
//		             console.log(dateSplitted +" : " +ms)
		             data.list[i].bookingDate1=ms;
//		             data.thirdPartyVoyageList[i].schStartDate = new Date(dateSplitted1);
		        	 }
		         }
				$scope.rowCollection = data.list;
			});
			$scope.checked1=false;
		}
		
		
	};

$scope.getBookingList();
 
  




$scope.printbooking = function(bookingNo) {
      
  	   var url = $stateParams.tenantid+'/app/booking/printbooking?bookingNo=' + bookingNo;
    
         var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
         wnd.print();
     
};


$scope.sendMailPrint = function(bookingNo) {
	   $http.post($stateParams.tenantid+'/app/booking/sendMailPrint',bookingNo).success(function(datas) {
		   

	    	if(datas.success ==true){
		        logger.logSuccess(datas.message);

	    	}else {
		        logger.logError(datas.message);

	    	}
		   
		  /* if(datas.success==true){
			   logger.logSuccess("Mail sent!");
		   }else{
			   logger.logError("Unable to send!");
		   }*/
	   });
	   
   
};
	
	$scope.cancel = function() {
		$state.go('app.operation.vesselarrival.list', {
			tenantid : $stateParams.tenantid
		});
	}

	
        
});
