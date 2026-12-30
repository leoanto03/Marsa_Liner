'use strict';
app.controller('bookingListCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector ,$window) {
	$scope.itemsByPage = 150;
	
	
	
	$scope.polList = [];
	$scope.podList = [];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.statusList =[];
	$scope.bookCopyFlag=false;
	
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
            checked:false,
           prevbooknum:'',
            cancelValue:'',
            fromDate:''	,
            toDate:'',
            fpod:'',
            origin:''
        };
	 
	//To Date
		var today = new Date();
	    var dd = today.getDate();
	    var mm = today.getMonth()+1;

	    var yyyy = today.getFullYear();
	    if(dd<10){
	        dd='0'+dd
	    } 
	    if(mm<10){
	        mm='0'+mm
	    } 
	    
 	    var currentDate = dd+'/'+mm+'/'+yyyy;
 	    
	    $scope.booking.dateTo = currentDate;
	//    
	   //From Date 
	    
	    var threeMonthAgo = new Date(
	    	    new Date().getFullYear(),
	    	    new Date().getMonth(), 
	    	    new Date().getDate()-7
	    	);
	    
 	    var dd1 = threeMonthAgo.getDate();
	    var mm1 = threeMonthAgo.getMonth()+1;
 	    var yyyy1 = threeMonthAgo.getFullYear();
 	    
	    if(dd1 <10){
	        dd1='0'+dd1
	    } 
	    if(mm1<10){
	        mm1='0'+mm1
	    } 
	    
	    var prevDate = dd1+'/'+mm1+'/'+yyyy1;
	    $scope.booking.dateFrom = prevDate;
     //
	    
	    
	 
	
	$scope.blStatusList = [
	             	       {id: 'Surrender BL', text: 'Surrender BL'},
	             	       {id: 'T/S BL', text: 'T/S BL'}, 
	             	       {id: 'Sea WayBill', text: 'Sea WayBill'},
	             	       {id: 'Ocean BL', text: 'Ocean BL'}, 
	             	       {id: 'RFS', text: 'RFS'},
	             	       {id: 'Pending', text: 'Pending'},
	             	 ];
	
	$scope.statusList = [{
    	id : 'Pending',
    	text : 'Pending'
    },
    {
    	id : 'Completed',
    	text : 'Completed'
    }]
    
			$scope.checked1 =false;
 			 $scope.userId=$('#empId').val();
 
			 
			 $scope.BookingCopy = function(bookingNo) {
					$location.url($stateParams.tenantid+'/booking/copy?bookingNo=' + bookingNo);
				}
		 
			 
				$scope.fileUpload =function(){
 					 ngDialog.open({
			                template : 'fileGenModal',
			                scope :$scope
			            });
					}
				
				

				 $scope.downloadFile=function(){
				        $("#tbPdfExport").bind('click', function() {
				        });
				        $('#tbPdfExport').simulateClick('click');
				    }
				 
					$rootScope.closeUpload = function() {
						ngDialog.close();
					};
					
					$scope.uploadContainerExcel = function(element) {
						
						console.log("excel file");
						$scope.excelfile = element.files[0];
						console.log($scope.excelfile);

					}
		 	 

			 
			 $rootScope.uploadBooking= function() {
				 console.log("inside uploadBooking");
					// loader.start();
					var excelfile = $scope.excelfile;
					var fileExtension = excelfile.name;
					var fName = [];
					fName = fileExtension.split(".");
					for (var i = 0; i < fName.length; i++) {
						if (fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS" || fName[i] == "XLSX") {
							var frmData = new FormData();
							frmData.append("file", excelfile);
							$.ajax({ type : "POST",
										url : $stateParams.tenantid+'/app/booking/uploadfileBooking',
										data : frmData,
										contentType : false,
										processData : false,
										success : function(response) {
											debugger;
											
											
											if (response.success==true) {
												
												console.log("Inside Upload");
											
												$('#loadclick').simulateClick('click');
												logger.logSuccess("Uploaded Successfully!");
												$state.reload();
												$scope.closeUpload();
												
											} else {  
												logger.logError("Sorry Error Occured");
												$scope.closeUpload();
												$scope.isUploadDiv = false;
				 							}
										}
									});
						}
					}
				}
 
			$scope.excelexport=function(bookingNo){
				$http.post($stateParams.tenantid+'/app/booking/excelexportBook?bookingNo=' + bookingNo).success(function(datas){
					
		            $("#emptyExport").bind('click', function() {
		            });
		            $('#emptyExport').simulateClick('click');
		            logger.logSuccess("Exported successfully!");
		     }).error(function(result) {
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
			
			  
			// get Agent List
			$http.get($stateParams.tenantid+'/app/ratequotation/agentList').success(function(datas) {
				  $scope.agentList = datas;
			});
	
	  
			    //vessel list
			$http.get($stateParams.tenantid+ '/app/commonUtility/getVesselList').success(function(data) {
				$scope.vesselList = data;
			});
			
			 $scope.$watch('booking.vessel', function(newValue, oldValue) {
			      if(newValue!=null && newValue!=undefined && newValue != ''){
			    	  $http.post($stateParams.tenantid+ '/app/commonUtility/getVoyageListByVessel',newValue).success(function(data) {
							$scope.voyageList = data;
			    	  });
			      }
			      if(newValue!=null && newValue!=undefined && newValue != '' && $scope.bookViaQt==true){
			    	  $http.post($stateParams.tenantid+ '/app/booking/getVoyListByVsl?pol='+$scope.booking.pol+'&pod='+$scope.booking.pod+'&ves='+newValue).success(function(data) {
							$scope.voyageList = data.voyList;
				    	  })
			      }
			    });
			 
			 if($scope.bookViaQt==true){
					$scope.booking.pol = angular.copy(dat.quoteBean.pol);
					$scope.booking.pod = angular.copy(dat.quoteBean.pod);
					$scope.booking.destination = angular.copy(dat.quoteBean.pod);

					
					$http.post($stateParams.tenantid+ '/app/booking/getVesselList?pol='+$scope.booking.pol+'&pod='+$scope.booking.pod).success(function(data) {
						$scope.vesselList = data.vesselList;
			    	  })
				}

			 $('#bookingNo1').selectivity({
			       ajax : {
			           url : $stateParams.tenantid+'/app/booking/getBookingCode',
			           dataType : 'json',
			           minimumInputLength : 4,
			           quietMillis : 250,
			           params : function(term, offset) {
			               return {
			            	   bookingNo : term,
			                   page : 1 + Math.floor(offset / 30)
			               };
			           },
			           processItem : function(item) {
			               return {
			                   id : item.id,
			                   text : item.text
			               };
			           },
			           results : function(data, offset) {
 			               return {
			                 
			                   results : data.lcbrBean,
			                   more : (offset + data.lcbrBean.length > data.total_count)
			               };
			           }
			       },
			       allowClear : true,
			       placeholder : ' ',
			       showSearchInputInDropdown : false,
			       templates : {
			           resultItem : function(item) {
			               return (
			               '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
			                       );
			           }
			       
			       }
			     
			   });
			 

			 $scope.getBookingListAll = function(bookingNo1) {
			        var frmNo = $("#bookingNo1 .selectivity-single-select-input").val();
			        $scope.booking.bookingNo=frmNo;
				 if($scope.booking.checked==true){
						$scope.checked1=true;
						$http.post($stateParams.tenantid+'/app/booking/list1',$scope.booking ).success(function(data) {
							
							for(var i =0;i<data.list.length;i++){
					        	 if(data.list[i].bookingDate != null){
					             var dateSplitted = data.list[i].bookingDate.split(" ");
					             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
					             var  ms = Date.parse(dateSplitted1);
 					             data.list[i].bookingDate1=ms;
 					        	 }
 					        	 if (data.list[i].bookingETDDate >= currentDate) {
										$scope.bookCopyFlag=true;
									}
					        	 //
					         }
							
							$scope.rowCollection = data.list;
							$scope.userAgent = data.userAgent;
							
							
						});
					}
				 else{
						$http.post($stateParams.tenantid+'/app/booking/listAll',$scope.booking ).success(function(data) {
							
							
							for(var i =0;i<data.list.length;i++){
					        	 if(data.list[i].bookingDate != null){
					             var dateSplitted = data.list[i].bookingDate.split(" ");
					             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
					             var  ms = Date.parse(dateSplitted1);
 					             data.list[i].bookingDate1=ms;
 					        	 }
 					        	 if (data.list[i].bookingETDDate >= currentDate) {
										$scope.bookCopyFlag=true;
									}
					        	 //
					         }
							$scope.rowCollection = data.list;
							$scope.userAgent = data.userAgent;
							
						});
						$scope.checked1=false;

				 }
					
					
					
				};
			  
	
	$scope.deleteBooking = function(bookingId) {
		 ngDialog.openConfirm().then(function() {
			 $http.post($stateParams.tenantid+'/app/booking/delete', bookingId).success(function(data) {
				 
				
					if(data.success == true){
						
						//logger.logSuccess('Booking Deleted Successfully.')
						
						logger.logSuccess('Booking Deleted Successfully.')
						//$scope.getBookingList();
					}else{
						if(data.message != null && data.message != ''){
							logger.logError(data.message)
						}else{
							logger.logError("This Booking No is already Referred.Hence data cannot be deleted!");
						}
					}
				});
		 });
	};
	
	$scope.cancelBooking = function(bookingId) {
		 $rootScope.bookingNo = bookingId;
		$http.post($stateParams.tenantid+'/app/booking/checkCroCreatedForBooking', bookingId).success(function(data) {
			if(data.success == true){
				
				 ngDialog.open({
				        scope : $scope,
				        template : 'deliveryOrderpop',
				        controller : $controller('bookingcancelpopctrl', {
				            $scope : $scope
				        }),
				        className : 'ngdialog-theme-plain',
				        showClose : true,
				        closeByDocument : false,
				        closeByEscape : false

				    });
			}else{
					logger.logError(data.message);
				
			}
	})
	};
	
	
	$scope.add = function() {
        $state.go('app.documentation.booking.add',{tenantid:$stateParams.tenantid});
    };
    
    	$scope.viewQuote = function(booking) {
        //$window.open('/#/swifly/master/inventory/quotation/view?quotationNo='+booking);
    		$window.open('/#/swifly/master/inventory/ratequotation/view?ratequotationNo='+booking+ '&ViewFlag='+true);

        };  
 
         $scope.viewDraft = function(limit, offset) {
		      $state.go('app.documentation.booking.pendinglist',{tenantid:$stateParams.tenantid});
		  };
    
	$scope.editBooking = function(bookingNo,croStatus,blStatus,cancelValue ) {
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}else{
		$location.url($stateParams.tenantid+'/booking/edit?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
	}
	
	
	$scope.viewInvoiceCond = function(bookingNo){
 			 
			 $http.get($stateParams.tenantid+'/app/booking/invoiceCheck?bookingNo='+bookingNo).success(function(datas) {
				
				 $scope.invoiceStatus = datas.invoiceStatus;
				 
				 ngDialog.open({
		               template : 'views/salesmarketing/booking/bookingInvoicePopup',
		               scope :$scope
		           });
			 });
		 
  	 }
	
  	 $scope.closePop=function(){
           ngDialog.close();
       }
  	 
    
	$scope.editBookingquote = function(bookingNo,croStatus,blStatus,cancelValue) {
		
		$http.get($stateParams.tenantid+'/app/booking/invoiceCheck?bookingNo='+bookingNo).success(function(datas) {
			 
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}
		else if(datas.invoiceStatus == 'Completed' && datas.polvw!='Y'){
			 logger.logError("NOTE: Invoice already Raised for the booking No "+bookingNo+"..!!");
		}
		else{
		$location.url($stateParams.tenantid+'/booking/bookingQuote?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
		
		});
		
	}
	
//Anbu
	
	$scope.editBookingType = function(bookingNo,croStatus,blStatus,cancelValue) {
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}
		
	else{
		$location.url($stateParams.tenantid+'/booking/bookingType?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
	}
	

	
    
	$scope.editBookingTemp = function(bookingNo,croStatus,blStatus,cancelValue) {
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}
	
		else{
		$location.url($stateParams.tenantid+'/booking/bookingTemp?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
	}
	
	
	   
	$scope.editBookingAddCharge = function(bookingNo,croStatus,blStatus,cancelValue) {
		if(cancelValue == true){
			 logger.logError("NOTE: BOOKING CANCELED CAN’T EDIT..!!");
		}
	
		else{
		$location.url($stateParams.tenantid+'/booking/bookingAddCharge?bookingNo='+bookingNo+'&croStatus='+croStatus+'&blStatus='+blStatus);
		}
	}
	
	
	
	

	$scope.bookingReleaseFlag = function(bookingNo,bookingtypeview,quoteAgent) {	
		
		$http.post($stateParams.tenantid+'/app/booking/checkReleaseBL', bookingNo).success(function(data) {
			if(data.success == true){
				 logger.logSuccess("Release BL Updated !");
			
			}else{
			
					logger.logError("Error in Release BL !");
				
			}
	})
	};
	
	
	
	
	
	
	$scope.viewBooking = function(bookingNo,croStatus ) {
		$location.url($stateParams.tenantid+'/booking/view?bookingNo='+bookingNo+'&croStatus='+croStatus+ '&ViewFlag='+true);
	}
	
	$scope.createCRO = function(bookingNo ) {
		$location.url($stateParams.tenantid+'/master/inventory/containerReleaseOrder/edit?bookingCode=' + bookingNo);
	}
	
	  $http.get($stateParams.tenantid+ '/app/commonUtility/getCustomerListBooking').success(function(data) {
			$scope.customerList = data;
		});
	  
	  /*$http.get($stateParams.tenantid+ '/app/commonUtility/getPort').success(function(data) {
			$scope.portList = data.commonUtilityBean;
		});*/
	 
	  
	  $http.post($stateParams.tenantid+'/app/serviceMaster/getPortList').success(function(datas) {
		   
		  $scope.portList=datas;
	  });
	  
		$http.post($stateParams.tenantid+'/app/ratequotation/getDropdown').success(function(datas) {
			
			
			$scope.portListTransHub=datas.getPotTransHub;
		});
		
		
		$http.get($stateParams.tenantid+ '/app/commonUtility/getPortCode').success(function(data1) {
			 $scope.podList= data1.commonUtilityBean;
		});
		
		
		 $http.post($stateParams.tenantid+'/app/commonUtility/getOriginDestination').success(function(data) {
			   
				$scope.originList=data;
				
				        		
		});
	  
	  /*$http.get($stateParams.tenantid+ '/app/commonUtility/getFpodList').success(function(data) {
			$scope.portList = data;
		});
	   */
	 
	  
	    $scope.reset = function() {
		  $scope.booking = {
		    		
		            customer : '',
		            voyage  : '',
		            vessel  : '',
		            origin:'',
		            pol : '',
		            pod:'',
		            fpod:'',
		            bookingNo:'',
		            bookingNo1:'',
		            status : '',
		            blStatus : '',
		            invoiceStatus : '',
		            checked:false,
		            hubChecked : false,
		            cancelValue:'',
		            
		            	fromDate:''	,
		            	toDate:''
		        };
		/*  $http.get($stateParams.tenantid+ '/app/commonUtility/getbookingList').success(function(data) {
				$scope.bookingList = data;
			}).error(function(data) {
	        });*/
	    	$scope.checked1 =false;
	    }
	    
	    
	    
	    
	    //Excel Export	
		 $scope.exportExcel = function(){

		            $http.post($stateParams.tenantid+'/app/booking/ExportExceldetails', $scope.booking).success(function(response) {
		                if(response){
		                    $("#Export").bind('click', function() {
		                    });
		                    $('#Export').simulateClick('click');
		                    logger.logSuccess("Exported successfully!");
		                }else{
		                    logger.logError("Failed to export");
		                }
		                
		            }).error(function(response) {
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
		  
		    //Excel Export	
			 $scope.exportExcel1 = function(){

			            $http.post($stateParams.tenantid+'/app/booking/ExportExcel1', $scope.booking).success(function(response) {
			                if(response){
			                    $("#newExport").bind('click', function() {
			                    });
			                    $('#newExport').simulateClick('click');
			                    logger.logSuccess("Exported successfully!");
			                }else{
			                    logger.logError("Failed to export");
			                }
			                
			            }).error(function(response) {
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
	
			  
			  
			  
			  
			  //PRINT
			  
			  
			  
			     $scope.printbooking = function(bookingNo) {
			           
			       	   var url = $stateParams.tenantid+'/app/booking/printbooking?bookingNo=' + bookingNo;
			         
			              var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			              wnd.print();
			          
			   };
			   
			   
			   //SEND MAIL
			   
			   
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
				     
			  
				// Popup for Allocated Containers
			     $scope.viewContainers = function(value){
				     	   $rootScope.booking = value;
				     	   ngDialog.open({
				        		scope: $scope,
				        		template: '/views/salesmarketing/booking/AllocatedContainersForBooking',
				        		controller: $controller('ContainersAllocatedCtrl', {
				        		$scope: $scope,
				        		$http:$http,
				        		ngDialog:ngDialog,
				        		logger:logger,
				        		$injector:$injector,
				        		sharedProperties:sharedProperties,
				        		toaster:toaster,
				        		$rootScope:$rootScope
				        		}),
				        		className: 'ngdialog-theme-plain',
				        		showClose: false,
				        		closeByDocument: false,
				        		closeByEscape: false,
				        		preCloseCallback : $scope.getList
				        		});
				        };
				        
				        $scope.noCnfrm = function() {
				    		ngDialog.close();
				    	}
				        
});

app.controller('bookingcancelpopctrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,validationService) {
	

	$scope.booking = {
			bookingcancelreason:''
	}

	 $scope.booking.bookingNo = $rootScope.bookingNo;
	  
	function isEmpty(val){
	    return (val === undefined || val == null || val.length <= 0) ? true : false;
	}
	 
	 $scope.saveData = function(blForm1) {
		 if($scope.booking.bookingcancelreason){
			 	$http.post($stateParams.tenantid+'/app/booking/cancelBooking' ,$scope.booking).success(function(result) {
			 		if (result.success == true) {
			 			  ngDialog.close();
	            logger.logSuccess("Booking Cancelled Successfully!");
	            $window.location.reload();
	           $state.go('app.salesmarketing.booking.list',{tenantid:$stateParams.tenantid});
	          

	        } else {
	        	logger.logError(result.message);
	        }
	    }).error(function(result) {
 		 
 });
		 }else{
			 logger.logError("Please enter cancel remarks..!!");
		 }
	 }
	 $scope.closeUpload = function(){
	        ngDialog.close();
	        $state.reload();
	  }
	 
		
	
	
});


app.controller('ContainersAllocatedCtrl', function($scope, $state, $http, $location, sharedProperties,toaster,
		$injector,logger,ngDialog,$rootScope,$controller,$stateParams) {
	
	 
	$scope.gateoutList =[];
	 $scope.shipmentContainerList =[];
$scope.bookingmergelist= [];			
			var obj;
			obj = $rootScope.booking;
			   $http.post($stateParams.tenantid+'/app/booking/AllocatedContainerList',obj).success(function(datas) {
 				          $scope.gateoutList = datas.gateoutContainersList;
				          $scope.shipmentContainerList = datas.shipmentAssignedList;
				          $scope.bookingmergelist = datas.bookingmergelist;

				       //   $scope.unAllocateList = datas.unAssignedList;

			          }).error(function(datas) {
			      });
			   

			   $scope.noCnfrm = function() {
		    		ngDialog.close();
		    	}
		        

		});

