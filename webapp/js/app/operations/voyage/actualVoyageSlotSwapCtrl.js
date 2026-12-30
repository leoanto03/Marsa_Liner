'use strict';
app.factory('ACTUALVOYAGESLOTSWAP',function($http,$q,logger){
    var ACTUALVOYAGESLOTSWAP=new Object();
    ACTUALVOYAGESLOTSWAP.getActualVoyageList=function(obj){
        var voyageData=$q.defer();
        var List;
        $http.post('voyage/actualVoyageslot/getActualVoyageList',obj).success(function(actualVoyageResultBean){
            if(actualVoyageResultBean.success=true){
                voyageData.resolve(actualVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    
    ACTUALVOYAGESLOTSWAP.getActualVoyagefilterList=function(obj){
        var voyageData=$q.defer();
        var List;
        $http.post('voyage/actualVoyageslot/getActualVoyagefilterList',obj).success(function(actualVoyageResultBean){
            if(actualVoyageResultBean.success=true){
                voyageData.resolve(actualVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    
    ACTUALVOYAGESLOTSWAP.getActualVoyageViewList=function(obj){
        var voyageData=$q.defer();
        var List;
        $http.post('voyage/actualVoyageslot/getActualVoyageViewList',obj).success(function(actualVoyageResultBean){
            if(actualVoyageResultBean.success=true){
                voyageData.resolve(actualVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    return ACTUALVOYAGESLOTSWAP;
    
})
app.controller('actualVoyageSlotSwapCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,ACTUALVOYAGESLOTSWAP,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.actualVoyageList = [];
    $scope.rowCollection = [];
    $scope.voyageHeader={
            voyageId:'',
            actualStartDate :'',
            actualEndDate :'',
            scheduleStartDate:'',
            scheduleEndDate:''
    };
    $scope.getActualVoyageList=function(){
     $scope.tempList=ACTUALVOYAGESLOTSWAP.getActualVoyageList($scope.voyageHeader);
     $scope.tempList.then(function(data){
         $scope.actualVoyageList=data.actualVoyageList;
         $scope.voyageList=data.voyageList;
         console.log($scope.actualVoyageList)
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.actualVoyageList);
         
         //forloop date time split
         for(var i =0;i<data.actualVoyageList.length;i++){
             var dateSplitted = data.actualVoyageList[i].scheduleStartDate.split(" ");
             var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
             var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
             console.log(dateSplitted +" : " +ms)
             data.actualVoyageList[i].vesselName1=ms;
         }

              
              //forloop date time split
              for(var i =0;i<data.actualVoyageList.length;i++){
                  var dateSplitted = data.actualVoyageList[i].scheduleEndDate.split(" ");
                  var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                  var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                  console.log(dateSplitted +" : " +ms)
                  data.actualVoyageList[i].voyageId1=ms;
                  
              }
            
             
         
     })
    }
    
    $scope.getActualVoyageListFiltr=function(){
        $scope.tempList=ACTUALVOYAGESLOTSWAP.getActualVoyagefilterList($scope.voyageHeader);
        $scope.tempList.then(function(data){
            
        
            
            
            $scope.actualVoyageList=data.actualVoyageList;
            $scope.voyageList=data.voyageList;
            console.log($scope.actualVoyageList)
            $scope.rowCollection = [];
            $scope.rowCollection = $scope.rowCollection.concat($scope.actualVoyageList);
            
            
         
            
            
            
            
            
            
            
        })
       }
    
    $scope.viewVoyage = function(objVoyage){
        console.log(objVoyage);
        $location.url('operations/voyage/actualVoyageSlotSwap/view?voyageId='+objVoyage.voyageId+'&vesselName='+objVoyage.vesselName+'&vesselCode='+objVoyage.vesselCode);
    }
    
        $scope.getActualVoyageList();        

    $scope.searchActualVoyage = function(){
       $scope.getActualVoyageListFiltr();
   }
    });
app.controller('actualVoyageSlotSwapViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,ACTUALVOYAGESLOTSWAP,$state,sharedProperties) {
    $scope.viewRowCollection = [];
    $scope.actualVoyageDtlList=[];
	$scope.voyageHeader = {
		vesselCode: '',
		voyageId: '',
		actualStartDate: '',
		actualEndDate: '',
		activityType: '',
		serviceName: '',
		totalPortTime: '',
		totalSteamingTime: '',
		totalVoyageTime: '',
		vesselName: '',
		lastModifiedBy: '',
		closedBy: '',
		lastModifiedDt: ''

	};
    $scope.completionDateObj={
            voyageId:'',
            completionDate:'',
            completionStatus:'',
                bunkerOffHireFromFo:'',
                bunkerOffHireFromFoRate:'',
                bunkerOffHireFromDo:'',
                bunkerOffHireFromDoRate:'',
                bunkerOffHireFromLsmgo:'',
                bunkerOffHireFromLsmgoRate:'',
                bunkerOffHireFromVlsfo:'',
                bunkerOffHireFromVlsfoRate:''
    }
    
    $scope.closeVoyageDelayReason = '';
    
    $scope.totalPortTime=0;
    $scope.totalSteamingTime=0;
    $scope.totalVoyageTime=0;
    $scope.getActualVoyageViewList=function(obj){
        $scope.tempList=ACTUALVOYAGESLOTSWAP.getActualVoyageViewList(obj);
        $scope.tempList.then(function(data){
            $scope.viewRowCollection = [];
            console.log(data)
            $scope.voyageHeader=data.actualVoyageHdrList[0];
            $scope.actualVoyageDtlList=data.actualVoyageDtlList;
            $scope.completionDateObj=data.completionDateBean;
            $scope.startDatee=data.prevStartComplDate;
            $scope.viewRowCollection = $scope.viewRowCollection.concat($scope.actualVoyageDtlList);
            $scope.timeCalculation($scope.actualVoyageDtlList);
            $scope.averageSpeed= Math.round(data.averageSpeed*10)/10;
            if($scope.completionDateObj.completionStatus == 'Close'){
                $('#close_voyage_btn').hide();
                var voyageId = $location.search().voyageId;
                $http.get('voyage/actualVoyageslot/getQuantity?voyageId='+voyageId).success(function(data) {
                    console.log(data);
                    $scope.completionDateObj.bunkerOffHireFromFo=data.bunkerOffHireFromFo;
                    $scope.completionDateObj.bunkerOffHireFromFoRate=data.bunkerOffHireFromFoRate;
                    $scope.completionDateObj.bunkerOffHireFromDo=data.bunkerOffHireFromDo;
                    $scope.completionDateObj.bunkerOffHireFromDoRate=data.bunkerOffHireFromDoRate;
                    $scope.completionDateObj.bunkerOffHireFromLsmgo=data.bunkerOffHireFromLsmgo;
                    $scope.completionDateObj.bunkerOffHireFromLsmgoRate=data.bunkerOffHireFromLsmgoRate;
                    $scope.completionDateObj.bunkerOffHireFromVlsfo=data.bunkerOffHireFromVlsfo;
                    $scope.completionDateObj.bunkerOffHireFromVlsfoRate=data.bunkerOffHireFromVlsfoRate;
                    //$scope.completionDateObj.voyageId = voyageId;
                }).error(function(data) {
                });
            }else{
                $('#close_voyage_btn').show();
            }
        })
       }
    if($location.search().voyageId != undefined && $location.search().voyageId != ''){
        var obj={
                'voyageId':$location.search().voyageId,
                'vesselCode':$location.search().vesselCode
        }
        $scope.getActualVoyageViewList(obj);
    }
    if( $location.search().vesselName != undefined){
        $scope.voyageHeader.vesselName=$location.search().vesselName;
    }
    
    $scope.timeCalculation = function(actualVoyageDtlList){
        var totalPortTime;
        var totalSteamingTime;
        var totVoyageTime;
        var totPortHour=0;
        var totPortMin=0;
        var totSteamingHour=0;
        var totSteamingMin=0;
       
        for(var index in actualVoyageDtlList){
            var portHour=actualVoyageDtlList[index].portStayHour
            var portContHour=actualVoyageDtlList[index].portStayContHour;
            var portMin=actualVoyageDtlList[index].portStayMin;
            var steamingHour=actualVoyageDtlList[index].steamingHour;
            var steamingContHour=actualVoyageDtlList[index].steamingContHour;
            var steamingMin=actualVoyageDtlList[index].steamingMin;
            if(portHour != null && portHour != '')
                totPortHour +=parseInt(portHour);
            if(portContHour != null && portContHour !='')
                totPortHour += parseInt(portContHour);
            if(portMin != null && portMin != '')
                totPortMin +=parseInt(portMin);
           if(steamingHour != null && steamingHour != '')
               totSteamingHour += parseInt(steamingHour);
           if(steamingContHour != null && steamingContHour != '')
               totSteamingHour += parseInt(steamingContHour);
           if(steamingMin != null && steamingMin !='')
               totSteamingMin+=parseInt(steamingMin);
            }
        if(totPortMin > 60){
            totPortHour+=parseInt(totPortMin)/60;
            totPortMin=parseInt(totPortMin)%60;
        }
        if(totSteamingMin > 60){
            totSteamingHour+=parseInt(totSteamingMin)/60;
            totSteamingMin=parseInt(totSteamingMin)%60;
        }
        var totVoyageDays=0;
        var totVoyageHours=0;
        var totVoyageMins=0;
        if(totPortHour > 0 || totSteamingHour > 0){
             totVoyageDays=(parseInt(totPortHour)+parseInt(totSteamingHour))/24;
             totVoyageHours=(parseInt(totPortHour)+parseInt(totSteamingHour))%24;
             totVoyageMins=parseInt(totPortMin)+parseInt(totSteamingMin);
            if(totVoyageMins > 60){
                totVoyageHours+=parseInt(totVoyageMins)/60;
                totVoyageMins=parseInt(totVoyageMins)%60;
            }
        }
       $scope.totalPortTime=parseInt(totPortHour) +" Hrs " +parseInt(totPortMin) +" Mins";
       $scope.totalSteamingTime=parseInt(totSteamingHour) +" Hrs "+ parseInt(totSteamingMin) +" Mins";
       if($scope.startDatee=='' || $scope.startDatee==undefined || $scope.startDatee==null){
           $scope.startDatee = $scope.voyageHeader.scheduleStartDate; 
       }
//       $scope.totalVoyageTime=parseInt(totVoyageDays) +" Days "+ parseInt(totVoyageHours) +" Hours "+ parseInt(totVoyageMins) +" Mins";
       var days = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'days')
       var hours = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'hours'); //2039 hours, but it gives total hours in given miliseconds which is not expacted.
       hours = hours - days*24;  // 23 hours
       var minutes = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'minutes'); //2039 hours, but it gives total hours in given miliseconds which is not expacted.
       minutes = minutes - (days*24*60 + hours*60);
       $scope.totalVoyageTime= days+"Days "+hours+"Hrs "+minutes+"Mins ";
       $scope.voyageHeader.totalPortTime = $scope.totalPortTime;
       $scope.voyageHeader.totalSteamingTime = $scope.totalSteamingTime;
       $scope.voyageHeader.totalVoyageTime = $scope.totalVoyageTime;
    }
    
    $scope.cancel = function(){
        $location.path('operations/voyage/actualVoyageSlotSwap');
    }
    
    $scope.closeVoyage = function(){
        var voyageId=$scope.completionDateObj.voyageId;
        if($scope.completionDateObj.completionDate == '') {
            logger.logError('Please select completion time')
        }else{
			
			// ADDED : LOGIC FOR POPUP FOR CHECKING DATE
			
			// Getting difference between voyage closing date and current date			

			let parts = $scope.completionDateObj.completionDate.split(/[\/\s:]+/);
			let day = parts[0];
			let month = parts[1];
			let year = parts[2];
			let hour = parts[3];
			let min = parts[4];
			var voyageClosingDate = new Date(year, month - 1, day, hour, min);
			$scope.currentDate = new Date();

			// Calculating the difference in days
			let wod = voyageClosingDate.getDay();

			// If actual closing time is between Friday 12:00pm and Sunday 6:00pm, then calculate difference from Sunday 6:00pm
			let actualClosingDateTemp = voyageClosingDate;
			if ((wod == 5 && hour >= 12)) {
				actualClosingDateTemp.setDate(voyageClosingDate.getDate() + 2);
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			} else if ((wod == 6)) {
				actualClosingDateTemp.setDate(voyageClosingDate.getDate() + 1);
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			} else if ((wod == 0 && hour < 18)) {
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			}

			var differenceInMs = $scope.currentDate - actualClosingDateTemp;
			

			// Convert the difference from milliseconds to days
			var differenceInDays = differenceInMs / (1000 * 60 * 60 * 24);

			if (differenceInDays > 1) {
				$scope.voyageClosingDateStr = angular.copy($scope.completionDateObj.completionDate);
				setCurrentDateStr();
				showConfirmCloseVoyagePopup();
			} else {
			    $scope.confirmCloseVoyage();
			}
        
      }
    }
    
	function showConfirmCloseVoyagePopup() {
		ngDialog.close();
		ngDialog.open({
			template: 'close_voyage_popup',
			scope: $scope,
			controller: 'actualVoyageViewCtrlPop'
		});
	}
    
    
    $scope.confirmCloseVoyage = function() {
		ngDialog.close();
		$scope.completionDateObj.voyageId= $scope.voyageHeader.voyageId;
		$http.post("voyage/actualVoyageslot/checkVoyageNextPrtSelected",$scope.completionDateObj).success(function(response) {
        if (response.success) {
            var myURL = 'voyage/actualVoyageslot/closeVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : $scope.completionDateObj,
            }).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Voyage Closed Successfully");
                    $location.path('operations/voyage/actualVoyageSlotSwap');
                } else {
                    if (data.message != "") {
						logger.logError(data.message);
					} else {
						logger.logError("Error in Closing Voyage!");
					}
                }
            }).error(function(data) {
                logger.logSuccess("Error in Closing Voyagee!");
            });
		} else {
            logger.logError(response.message);
		}
    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
    
	}
	
	function setCurrentDateStr() {
		// Create a new Date object
		let date = new Date();

		// Get day, month, year, hours, and minutes from the Date object
		let day = date.getDate();
		let month = date.getMonth() + 1; // Month starts from 0, so add 1
		let year = date.getFullYear();
		let hours = date.getHours();
		let minutes = date.getMinutes();

		// Add leading zeros if necessary
		day = (day < 10) ? '0' + day : day;
		month = (month < 10) ? '0' + month : month;
		hours = (hours < 10) ? '0' + hours : hours;
		minutes = (minutes < 10) ? '0' + minutes : minutes;

		// Construct the formatted string
		$scope.currentDateStr = day + '/' + month + '/' + year + ' ' + hours + ':' + minutes;

	}
	
	
	
  /*  $scope.$watch('completionDateObj.completionDate',function(newValue,oldValue){
        var from = oldValue;
        from=$scope.changeDateFormat(from);
        var to=$scope.changeDateFormat(newValue);
        if (to < from) {
            logger.logError("date should be greater than completiont Date");
            $scope.completionDateObj.completionDate=oldValue;
        }

    });*/
    $scope.changeDateFormat = function(dateStr){
        var dateTime='';var time='';var date='';
        if(dateStr != ''){
             dateTime=dateStr.split(' ');
             time=dateTime[1].split(':')
             date = dateTime[0].split("/");
             return new Date(date[2], date[1] - 1, date[0],time[0],time[1]);
        }
    }
    
    
    //excel export 
    $scope.excel=function(voyageHeader,displayedCollection,totalPortTime,totalSteamingTime,totalVoyageTime){    

        console.log(totalVoyageTime);
  
        var objWholeData = {
                'actualVoyageHdrBean' :  voyageHeader  ,
                'actualVoyageDtlList' : displayedCollection,  
            };  
        
        console.log("whole data");
        console.log(objWholeData);

    $http.post("voyage/actualVoyageslot/generateExcel",objWholeData).success(function(response) {
        
        $("#tbPdfExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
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
});
app.controller('actualVoyageViewCtrlPop', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGESLOTSWAP, $state, sharedProperties) {
	
	$scope.popupConfirm = function() {
		$scope.completionDateObj.voyageClosingDelayReason = $scope.closeVoyageDelayReason;
		$scope.confirmCloseVoyage();
	}
	
	$scope.popupCancel = function() {
		$scope.closeVoyageDelayReason = null;
		ngDialog.close();
	}
	
})