'use strict';
app.controller('salesUpdateEntryListCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	            $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;      
	                
	            
	            
	            $scope.salesSupport={
	            		
	            		fromDate:'',
	            		toDate:'',
	            		customer:'',
	            		visitdtFrom:'',
	            		visitdtTo:'',
	            		createdBy:''
	            		
	            		
	            }
	                   
	  
	           $scope.add = function() {
	               $state.go('app.crm.salesUpdateEntry.salesUpdateEntryAdd',{tenantid:$stateParams.tenantid});    
	            };
	            
	           $scope.editRow = function (salesSupportId){
	               $state.go('app.crm.salesUpdateEntry.salesUpdateEntryEdit',{salesSupportId:salesSupportId});
	           }
	          
	           $scope.view = function(salesSupportId 	){
	              $state.go('app.crm.salesUpdateEntry.salesUpdateEntryView',{salesSupportId:salesSupportId});
               }  
	                             
	         $scope.search=function(){
	        	   
                $http.post('app/salesSupport/list',$scope.salesSupport).success(function(datas) {
                    console.log(datas);
                    $scope.rowCollection = datas;
                   
                    if($scope.rowCollection.length>0){
                    for(var i=0; i<$scope.rowCollection.length;i++){
                    	
                    	if($scope.rowCollection[i].tentVstDate==='01/01/0001'){
                    		
                    		$scope.rowCollection[i].tentVstDate ='-';
                        }
                    	 if($scope.rowCollection[i].followUpDate==='01/01/0001'){
                    		
                    		$scope.rowCollection[i].followUpDate ='-';
                        }
                        if($scope.rowCollection[i].callDate==='01/01/0001'){
                    		
                    		$scope.rowCollection[i].callDate ='-';
                        }
                    }
                    }
                    
        	      }).error(function(datas) {
                  });
               };
           $scope.search();
           
           
           $scope.reset=function(){
        	   $scope.salesSupport={
	            		
	            		fromDate:'',
	            		toDate:'',
	            		customer:'',
	            		visitdtFrom:'',
	            		visitdtTo:''
	            }
           }
           
           
          $scope.delete=function(salesSupportId){
            ngDialog.openConfirm().then(function() {        
            var myURL = 'app/salesSupport/deleteSales?salesSupportId='+salesSupportId;
            $http({
                method : 'post',
                url : myURL,
                data : salesSupportId,
            }).success(function(data){
                if(data.isSuccess){
                    logger.logSuccess("Deleted Successfully");
                     $state.reload();
                }else{
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Error in Delete");
            });
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });
        }
	       
          
      	$scope.excelExport = function(){
	           
            $http.post('app/salesSupport/excelExport' ,$scope.salesSupport).success(function(data) {
                if(data){
                    ;
                    $("#containerIdle").bind('click', function() {
                    });
                    $('#containerIdle').simulateClick('click');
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



  
app.controller('salesUpdateEntryAddCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	            $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;  
	            $scope.operTypeList = [];
	            $scope.tentativeFlag=false;
	            $scope.customerDropList1=[];
	            $scope.employeeList = [];
	            $scope.isEdit = false;
	            
	            $scope.salessupportAdd={
	            		createdDate:'',
	            		callDate:'',
	            		customer:'',
	            		custExist:'',
	            		terrCode:'',
	            		conctPerson:'',
	            		conctPhone:'',
	            		conctMail:'',
	            		conctLoc:'',
	            		custType:'',
	            		commodity:'',
	            		operType:'',
	            		operPorts:'',
	            		visitReqd:false,
	            		tentVstDate:'',
	            		followUpDate:'',
	            		remarks:'',
	            		isPotential:'yes',
	            		capCode:'',
	            		salesSupportId:'',
	            		operTypeArr:'',
	            		followUpDtls: [],
	            		deletedList: [],
	                    
	            };         
	      
	            $scope.salessupportAdd.followUpDtls.push({id: 0,visitedBy: '', visitDate: today, remarks: ''})
	            var today = new Date();
	    		var dd = today.getDate();
	    		var mm = today.getMonth() + 1;
	    		var yyyy = today.getFullYear();
	    		var HH = today.getHours();
	    		var MM = today.getMinutes();
	    		if (dd < 10) {
	    			dd = '0' + dd;
	    		}
	    		if (mm < 10) {
	    			mm = '0' + mm;
	    		}
	    		if (HH < 10) {
	    			HH = '0' + HH
	    		}
	    		if (MM < 10) {
	    			MM = '0' + MM
	    		}
	    		var today = dd + '/' + mm + '/' + yyyy;
	    		
	    		
	    		$scope.salessupportAdd.createdDate=today;
	    		$scope.salessupportAdd.deletedList = [];
	    		$scope.salessupportAdd.deletedList.push(0);
	    		  
	    		$http.post('app/salesSupport/getcustomerSales').success(function(data) {
				  	
					  $scope.customerDropList1=data.customerList;
						        		
				});
	    		
	    		$http.get('app/salesSupport/employeeDropDown').success(function(data) {
					  $scope.employeeList=data;
				});
	            
	    		 $scope.new='New';
	    		 $scope.existing='Existing';
	    		 
	    		 if ($state.params.salesSupportId == undefined) { 
	    		  $scope.$watch('salessupportAdd.customer',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
							for(var j=0;j<$scope.customerDropList1.length;j++){
							if($scope.customerDropList1[j].text==newValue){
								$scope.salessupportAdd.capCode=$scope.customerDropList1[j].id;
							        $scope.newFlag=true;
							}
							}
							if( $scope.newFlag){
								$scope.salessupportAdd.custExist="Existing";
							} else {
								$scope.salessupportAdd.custExist="New";
								$scope.salessupportAdd.capCode="Not Applicable";
								$scope.salessupportAdd.terrCode="Not Applicable";
							}
							
						}
						
	    		  });
	    		 }
	    		  
	    		  $scope.$watch('salessupportAdd.capCode',function(newValue, oldValue) {
						if (newValue != ''&& newValue != undefined) {
	    		
							$http.post($stateParams.tenantid+ '/app/salesSupport/getCapcode?custCode='+$scope.salessupportAdd.capCode).success(
									function(datas) {
										
										if(datas.terrCode!=""){
											$scope.salessupportAdd.terrCode=datas.terrCode;	
										}else{
											$scope.salessupportAdd.terrCode="Not Applicable";
										}
										
						});
						}
	    		  });
	    		
	    		
	            $scope.visitreq = function(){
	            	
	            	if($scope.salessupportAdd.visitReqd==true){
	            		
	            		$scope.tentativeFlag=true;
	            	}else{
	            		$scope.tentativeFlag=false;
	            	}
	            }
	  
	        $scope.cancel = function() {
              $state.go('app.crm.salesUpdateEntry.salesUpdateEntryList',{tenantid:$stateParams.tenantid});
            };
	 
    
    
    
            $scope.custTypeList = [
            	{ id : ' Shipper',  text : ' Shipper' }, 
            	{ id : ' Consignee',  text : ' Consignee'  }, 
            	{ id : 'Notify Party',   text : 'Notify Party' }, 
            	{ id : 'Agreement Party', text : 'Agreement Party' }, 
            	{ id : 'JV Partner', text : 'JV Partner' }
        	  /*  { id : 'Indentor',  text : 'Indentor'  },
        	    { id : 'Others',  text : 'Others' }*/
           	 
        	   ];

	
            $scope.newList = [
       	     {id: 'Existing', text: 'Existing'},
       	     {id: 'New', text: 'New'}];
            
            $scope.operTypeList = [
          	     {id: 'CAT A', text: 'CAT A'},
          	     {id: 'CAT B NVOCC', text: 'CAT B NVOCC'},
          	     {id: 'CAT B MLO', text: 'CAT B MLO'},
          	   {id: 'CAT C SPL', text: 'CAT C SPL'},
          	   {id: 'CAT C', text: 'CAT C'}];
            
            
            
            $timeout(function() {
        	    
        	    $("#mlo_id").multiselect({
            	    maxHeight: 200, 
            	    includeSelectAllOption: true,
            	    selectAllText : 'Select All',
            	    enableFiltering : true,	
            	    disableIfEmpty: true,
            	    enableCaseInsensitiveFiltering: true,
            	    numberDisplayed: 1,
            	    onDropdownHide: function (event) {

            	    }
            	    });
        	   
        	   	}, 3, false);
        	   	
    	    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            
            
            
            
            //Save
               $scope.save = function(salessupportForm,salessupportAdd) {
            	   
            	 if($scope.salessupportAdd.callDate !='' && $scope.salessupportAdd.callDate !=null && $scope.salessupportAdd.callDate !=undefined)  {
            	   if($scope.salessupportAdd.operTypeArr!=undefined || $scope.salessupportAdd.operTypeArr!=null){
     				  var tempSlotServiceOpp=[];
     				  for(var i=0;i<$scope.salessupportAdd.operTypeArr.length;i++){
     					  tempSlotServiceOpp.push($scope.salessupportAdd.operTypeArr[i].id);
     				  }
     				  $scope.salessupportAdd.operType=  tempSlotServiceOpp.join(); 
     				  
     				  }
            		
            	   $http.post('app/salesSupport/save', $scope.salessupportAdd).success(function(result) {
                                
                                   if (result.success == true) {
                                      logger.logSuccess("Saved Successfully!");
                                      $state.go('app.crm.salesUpdateEntry.salesUpdateEntryList',{tenantid:$stateParams.tenantid});
                                      

                                   } else {
                                	   if(result.message!="" && result.message!=null){
                                		   logger.logError(result.message);
                                	   }else{
                                		   logger.logError("Error in save");
                                	   }
                                       
                                     
                                      
                                   }
                     	
                                 
                               });
            	  
               }else{
            	   
            	   logger.logError("Please enter the Call Date!!");
               }
                  };   
                  
                  
                  //Fetch Values
                  $scope.isEdit = false;
                  var salesSupportId = $state.params.salesSupportId;
                  if (salesSupportId == undefined) {

                  } else {
                	  $scope.isEdit=true;

                      $http.get('app/salesSupport/edit?salesSupportId=' +salesSupportId).success(function(result) {
                     	 
                          if (result.isEdit == false) {
                              logger.logError("Please Try Again");
                          } else {

                         	 $scope.salessupportAdd=result.salesUpdateEntryBean;
                         	 
                         	 
                         	 if($scope.salessupportAdd.tentVstDate=='01/01/0001'){
                         		 
                         		$scope.salessupportAdd.tentVstDate="";
                         	 }
                         	  if($scope.salessupportAdd.followUpDate=='01/01/0001'){
                         		 
                          		$scope.salessupportAdd.followUpDate="";
                          	 }
                         	  if($scope.salessupportAdd.callDate=='01/01/0001'){
                         		 
                           		$scope.salessupportAdd.callDate="";
                           	 }
                         	 
                         	  
                         	 if($scope.salessupportAdd.visitReqd==true){
         	            		
         	            		$scope.tentativeFlag=true;
         	            	}else{
         	            		$scope.tentativeFlag=false;
         	            	}
                         	  
                         	 $scope.tempslotList = [];
                     	    if($scope.salessupportAdd.operType==null){
                     	    	$scope.salessupportAdd.operType='';
                     	    
                     	    }
                     	    

                     	   //Anbu Added
                            $scope.compList = [];
                            $scope.salessupportAdd.mloShortName = $scope.salessupportAdd.operType;
                            var valArr = $scope.salessupportAdd.mloShortName.split(',');
                       	    console.log("valarr",valArr);
                       	    var i = 0, size = valArr.length;
                       	     for (i; i < size; i++) {
                       	     angular.forEach($scope.operTypeList, function(value, key) {
                       	    if (valArr[i] == value.id) {
                       	    $scope.compList.push(value);
                       	    }
                       	
                       	   });
                       	 
                       	 
                       	  }
                       	     
                       	  $scope.salessupportAdd.operTypeArr = $scope.compList;
                       	
                     	 $timeout(function() { 
                            	$("#mlo_id").multiselect('destroy');
                            	 $("#mlo_id").multiselect({
                            	 maxHeight : 400,
                            	 includeSelectAllOption : true,
                            	 selectAllText : 'Select All',
                            	 enableFiltering : true,
                            	 enableCaseInsensitiveFiltering : true,
                            	 filterPlaceholder : 'Search',
                            	 numberDisplayed: 1,
                            	 });
                            	 }, 3, false);
                            	 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                            
                     	    
                          }
                      }).error(function(data) {
                          console.log("data" + data);
                      });
                      
                      
                      
//                      $http.post($stateParams.tenantid+ '/api/slotPurchase/feederOperatorList').success(function(data1) {
//                          if(data1){
//                          $scope.mloShortNameList = data1;
//                  
                       console.log($scope.mloShortNameList )
                 //	$scope.thirdPartyHeader.mloShortName = $scope.compList;
                 	

                     
                          }	  
//                  	});
//                  }              
//                      
//                     

                  
               

                //update
                 $scope.update = function(salessupportForm,salessupportAdd) {

                          $scope.salessupportAdd.salesSupportId = $state.params.salesSupportId;
                          
                          
                          if($scope.salessupportAdd.visitReqd==false){
                        	  
                        	  $scope.salessupportAdd.tentVstDate="";
                          }
                          
                          if($scope.salessupportAdd.operTypeArr!=undefined || $scope.salessupportAdd.operTypeArr!=null){
             				  var tempSlotServiceOpp=[];
             				  for(var i=0;i<$scope.salessupportAdd.operTypeArr.length;i++){
             					  tempSlotServiceOpp.push($scope.salessupportAdd.operTypeArr[i].id);
             				  }
             				  $scope.salessupportAdd.operType=  tempSlotServiceOpp.join(); 
             				  
             				  }
                	      
                	                    	
                         $http.post('app/salesSupport/update',salessupportAdd).success(function(result) {
                             if (result) {
                                 logger.logSuccess("Updated successfully!");
                                 $state.go('app.crm.salesUpdateEntry.salesUpdateEntryList',{tenantid:$stateParams.tenantid});
                             } else {
                                 logger.logError("Error in update!");
                             }
                         }).error(function(data) {
                             console.log("data" + data);
                         });
                         
                         

                 };
 
	    
                 
                 $scope.addCredRow = function() {
     	            $scope.salessupportAdd.followUpDtls.push({id: 0,visitedBy : '', visitDate: today, remarks: ''});
                 }
                 $scope.removeCredRow = function() {
                	
                	var dtl = $scope.salessupportAdd.followUpDtls; 
                	 
                	// for delete list
                	if (!$scope.salessupportAdd.deletedList) {
                	    $scope.salessupportAdd.deletedList = [];
                	}
                	for(var i = 0; i< dtl.length; i++) {
                		if(dtl[i].id && dtl[i].select == true) {
                			let temp = 0;
                			temp = parseInt(dtl[i].id, 10)
                			$scope.salessupportAdd.deletedList.push(temp);
                		}
                	}
                	 
                	var tmpDelList = [];
 					for(var i=$scope.salessupportAdd.followUpDtls.length-1;i>=0;i--){
 						if($scope.salessupportAdd.followUpDtls[i].select==true){
 							tmpDelList.push($scope.salessupportAdd.followUpDtls[i]);
 							$scope.salessupportAdd.followUpDtls.splice(i, 1);
 						}
 					}
                	 
                	 
                 }
                 
                 $scope.selectRow = function(index) {
//                	 logger.logSuccess('Row No is ' + index);
                	 
                 }
                 
                 $scope.reset = function() {
                	 
                	 var keepCreatedDate = $scope.salessupportAdd.createdDate;   // save it

                	    $scope.salessupportAdd = {
                	        callDate:'',
                	        customer:'',
                	        custExist:'',
                	        terrCode:'',
                	        conctPerson:'',
                	        conctPhone:'',
                	        conctMail:'',
                	        conctLoc:'',
                	        custType:'',
                	        commodity:'',
                	        operType:'',
                	        operPorts:'',
                	        visitReqd:false,
                	        tentVstDate:'',
                	        followUpDate:'',
                	        remarks:'',
                	        isPotential:'yes',
                	        capCode:'',
                	        salesSupportId:'',
                	        operTypeArr:'',
                	        followUpDtls: [],
                	        deletedList: [],
                	        createdDate: keepCreatedDate         // put it back
                	    };
                	 
                	 
                	if($scope.isEdit) {
                		
                		 $http.get('app/salesSupport/edit?salesSupportId=' +salesSupportId).success(function(result) {
                         	 
                             if (result.isEdit == false) {
                                 logger.logError("Please Try Again");
                             } else {

                            	 $scope.salessupportAdd=result.salesUpdateEntryBean;
                            	 
                            	 
                            	 if($scope.salessupportAdd.tentVstDate=='01/01/0001'){
                            		 
                            		$scope.salessupportAdd.tentVstDate="";
                            	 }
                            	  if($scope.salessupportAdd.followUpDate=='01/01/0001'){
                            		 
                             		$scope.salessupportAdd.followUpDate="";
                             	 }
                            	  if($scope.salessupportAdd.callDate=='01/01/0001'){
                            		 
                              		$scope.salessupportAdd.callDate="";
                              	 }
                            	 
                            	  
                            	 if($scope.salessupportAdd.visitReqd==true){
            	            		
            	            		$scope.tentativeFlag=true;
            	            	}else{
            	            		$scope.tentativeFlag=false;
            	            	}
                            	  
                            	 $scope.tempslotList = [];
                        	    if($scope.salessupportAdd.operType==null){
                        	    	$scope.salessupportAdd.operType='';
                        	    
                        	    }
                        	    

                        	   //Anbu Added
                               $scope.compList = [];
                               $scope.salessupportAdd.mloShortName = $scope.salessupportAdd.operType;
                               var valArr = $scope.salessupportAdd.mloShortName.split(',');
                          	    console.log("valarr",valArr);
                          	    var i = 0, size = valArr.length;
                          	     for (i; i < size; i++) {
                          	     angular.forEach($scope.operTypeList, function(value, key) {
                          	    if (valArr[i] == value.id) {
                          	    $scope.compList.push(value);
                          	    }
                          	
                          	   });
                          	 
                          	 
                          	  }
                          	     
                          	  $scope.salessupportAdd.operTypeArr = $scope.compList;
                          	
                        	 $timeout(function() { 
                               	$("#mlo_id").multiselect('destroy');
                               	 $("#mlo_id").multiselect({
                               	 maxHeight : 400,
                               	 includeSelectAllOption : true,
                               	 selectAllText : 'Select All',
                               	 enableFiltering : true,
                               	 enableCaseInsensitiveFiltering : true,
                               	 filterPlaceholder : 'Search',
                               	 numberDisplayed: 1,
                               	 });
                               	 }, 3, false);
                               	 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                               
                        	    
                             }
                         }).error(function(data) {
                             console.log("data" + data);
                         });
                		
                	}
                	 
                 }
                 
                 
	});



    
app.controller('salesUpdateEntryViewCtrl', function($scope,$stateParams, $rootScope,$timeout, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window,$injector,$controller) 
{
               
                $scope.offsetCount = 0;
	            $scope.limitCount = 1000;
	            $scope.rowCollection = [];
	            $scope.rowCollection1 = [];
	            $scope.displayedCollection = [];
	            $scope.itemsByPage = 150;
	            $scope.numPages=0                        
	            $scope.isDelete=true;  
	            
	         
	            
	            $scope.salessupportAdd={
	            		createdDate:'',
	            		callDate:'',
	            		customer:'',
	            		custExist:'',
	            		terrCode:'',
	            		conctPerson:'',
	            		conctPhone:'',
	            		conctMail:'',
	            		conctLoc:'',
	            		custType:'',
	            		commodity:'',
	            		operType:'',
	            		operPorts:'',
	            		visitReqd:false,
	            		tentVstDate:'',
	            		followUpDate:'',
	            		remarks:'',
	            		isPotential:'yes',
	            		capCode:'',
	            		salesSupportId:''
	            		
	                    
	            };         
	      
	  
	        $scope.cancel = function() {
              $state.go('app.crm.salesUpdateEntry.salesUpdateEntryList',{tenantid:$stateParams.tenantid});
            };
	          
	          
	          
            $scope.isEdit = false;
            var salesSupportId = $state.params.salesSupportId;
            
            if (salesSupportId == undefined) {

            } else {
                $http.get('app/salesSupport/view?salesSupportId='+salesSupportId).success(function(result) {

             	 	 $scope.salessupportAdd=result;
         			 $scope.isEdit=true;
         			 
         			 if($scope.salessupportAdd.tentVstDate=='01/01/0001'){
                 		 
                  		$scope.salessupportAdd.tentVstDate="";
                  	 }
                  	  if($scope.salessupportAdd.followUpDate=='01/01/0001'){
                  		 
                   		$scope.salessupportAdd.followUpDate="";
                   	 }
                  	  if($scope.salessupportAdd.callDate=='01/01/0001'){
                  		 
                    		$scope.salessupportAdd.callDate="";
                    	 }
         			 
         			 
         			 if($scope.salessupportAdd.visitReqd==true){
  	            		
  	            		$scope.tentativeFlag=true;
  	            	}else{
  	            		$scope.tentativeFlag=false;
  	            	} 
         		
                }).error(function(data) {
                  console.log("data" + data);
              });
          }
            
	    
	});



    






    
    
    

