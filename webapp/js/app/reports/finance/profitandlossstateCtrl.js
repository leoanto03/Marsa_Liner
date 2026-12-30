'use strict';
    app.controller('profitAndLossStateController', function($scope, $rootScope,$http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout,$controller) {
        $scope.pl={
                fromDate:'',
                toDate:'',
                company:'',
                year:'',
                month:'',
                week:'',
                vesselcode:'',
                voyage:'',
                sector:'',
                checkmw:''
             }
        $scope.malaysia = false;
        $scope.sectorview = false;
        var companyCode = $("#companyCode").val();
        
        $('#pl_fromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        
        $('#pl_toDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

        if(companyCode=='C0029' || companyCode=='C0033'){
            $scope.malaysia = true;
        }else{
            $scope.malaysia= false;
        }

        $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    //$("div[id$='Block']").slideToggle(10);

       
        $scope.resetData = function() {
            $scope.pl = {

                    fromDate:'',
                    toDate:'',
                    company:'',
                    year:'',
                    month:'',
                    week:'',
                    vesselcode:'',
                    voyage:'',
                    sector:'',
                    checkmw:''
            };
            $scope.companyCodes='';
            $scope.cleardata('txtYear');
            $scope.cleardata('txtmonth');
            $scope.cleardata('txtweek');
            $scope.cleardata('textsector');
            $scope.cleardata('textvoyage');
            $scope.cleardata('txtCompanyCode');
        };
        $scope.cleardata = function(id) {
            $timeout(function() {
                $("#" + id).multiselect('deselectAll', false);
                $("#" + id).multiselect('updateButtonText');
                $("#" + id).multiselect('rebuild');

            }, 2, false);
        }
        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.from = 0;
            $scope.to = 100;
            $scope.companyGroupList = [];

            var url = 'app/profitlossstate/getVesselList';
            $http.get(url).success(function(data) {
                
           //     if (data.success == true) {
                 //   $scope.companyCodes = [];
                    $scope.companyGroupList = [];
                   
           //     }
            });
             
            $("#txtCompanyCode").multiselect({
                maxHeight: 200,   
                includeSelectAllOption: true,
                disableIfEmpty: true,
                enableCaseInsensitiveFiltering: true,
                onDropdownHide: function (event) {
                    
                }
              });
            
            console.log($('#form_code_id').val());
            $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                debugger;           
                $scope.companyList = datas;    
                $timeout(function() {
                    $('#txtCompanyCode').multiselect('deselectAll', false);
                    $('#txtCompanyCode').multiselect('updateButtonText');
                    $("#txtCompanyCode").multiselect('rebuild');
                    var arr=[];
//                    arr.push("string:D");
                   
//                    $scope.chequeDepoObj.customerTypes = 'D';
                   // }, 2, false);
                
                }, 2, false);
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                }).error(function(datas) {
            });
        };

        $scope.getTranslationList();
      /*  $scope.pl.groupid = $scope.companyGroupList.groupid;
        $scope.pl.groupname = $scope.companyGroupList.groupname;*/
        $scope.pl.vesselcode=$scope.companyGroupList.id;
        $scope.pl.vesselcode=$scope.companyGroupList.text;
       if($scope.pl.groupid != '' && $scope.pl.groupid != undefined){
           
           $("#txtCompanyCode").multiselect({
               maxHeight: 200,   
               includeSelectAllOption: true,
               disableIfEmpty: true,
               enableCaseInsensitiveFiltering: true,
               onDropdownHide: function (event) {
                   
               }
             });
           
           console.log($('#form_code_id').val());
           $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
               debugger;           
               $scope.companyList = datas;    
               $timeout(function() {
                   $('#txtCompanyCode').multiselect('deselectAll', false);
                   $('#txtCompanyCode').multiselect('updateButtonText');
                   $("#txtCompanyCode").multiselect('rebuild');
               
               }, 2, false);
               $("#multiselect-button").addClass("width_100 input-sm line-height-5");
               }).error(function(datas) {
           }); 
       }
        
        $scope.$watch('pl.groupid', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
               console.log(newValue);
             var url = 'app/companygroup/editDetList?groupId='+newValue;
             $http.get(url).success(function(data) {
                 $scope.companyCodes =[];

                 $scope.companyList = data.lCompanyGroupBean;
           
                 
                     var arr=[];
                     angular.forEach($scope.companyList, function(bean, idx) {                           

                         
                         $scope.companyCodes.push($scope.companyList[idx].id);
                     });

                 
                 
                 $("#txtCompanyCode").multiselect({
                     maxHeight: 200,   
                     includeSelectAllOption: true,
                     disableIfEmpty: true,
                     enableCaseInsensitiveFiltering: true,
                     selectAll : true,
                     onDropdownHide: function (event) {
                            
                     }
                   });
            //     var companyList = [];
                 $timeout(function() {
                     
                     $('#txtCompanyCode').multiselect('selectAll', true);
                     $('#txtCompanyCode').multiselect('updateButtonText');
                     $("#txtCompanyCode").multiselect('rebuild');
                 
                 }, 500, false);
                 $("#multiselect-button").addClass("width_100 input-sm line-height-5");
               
                
            }).error(function(data) {
                
           });
               
            } 
            
            else{
                
                
                $("#txtCompanyCode").multiselect({
                    maxHeight: 200,   
                    includeSelectAllOption: true,
                    disableIfEmpty: true,
                    enableCaseInsensitiveFiltering: true,
                    onDropdownHide: function (event) {
                        
                    }
                  });
                
                console.log($('#form_code_id').val());
                $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
                    debugger;           
                    $scope.companyList = datas;    
                    $timeout(function() {
                        $('#txtCompanyCode').multiselect('deselectAll', false);
                        $('#txtCompanyCode').multiselect('updateButtonText');
                        $("#txtCompanyCode").multiselect('rebuild');
                    
                    }, 2, false);
                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                    }).error(function(datas) {
                }); 
            }
        });
        
        $scope.viewProfitLoss = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            
            $http.post('app/profitloss/generatePLReport',$scope.pl).success(function(datas) {
                debugger;
                $scope.populateProfitAndLossGrid(datas);
                console.log(datas);
                }).error(function(datas) {
            });
        }
        
        $scope.viewProfitLossNew = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitloss/generatePLReportNew',$scope.pl).success(function(datas) {
                debugger;
                
                $scope.profitLoss=datas;
                console.log(datas);
                }).error(function(datas) {
            });
        }
        
        $scope.yearList = [];
        
        var year = {};
        
  var year = {};
        
        year.id = '2023';
        year.text = '2023';
        $scope.yearList.push(year)
        year = {};
          year.id = '2024';
        year.text = '2024';
        $scope.yearList.push(year) 
    
        year = {};
             year.id = '2025';
        year.text = '2025';
        $scope.yearList.push(year)
        year = {};
             year.id = '2026';
        year.text = '2026';
        year = {};
	        year.id = '2027';
	        year.text = '2027';
	    year = {};
	        year.id = '2028';
	        year.text = '2028';
        $scope.yearList.push(year)
            
            $timeout(function() { 
                
                $("#txtYear").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                      var groupCodes = "";
                      if($scope.pl.objGroupCodes.length>0){
                          angular.forEach($scope.pl.objGroupCodes, function (item, key) {
                              debugger;
                              if($scope.pl.objGroupCodes.length>0){
                                  debugger;
                                  if($scope.pl.objGroupCodes[key]!=undefined){
                                      
                                      var companyCode = item;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item;
                                      }else{
                                          groupCodes +=","+ item;
                                      }       
                                      $scope.pl.year = groupCodes;
                                  }                             
                              }                              
                          });
                      }else{
                          $scope.pl.year = '';
                      }
                      console.log($scope.pl.year);
                    }
                  });
                $("#txtYear").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
      /*  }).error(function(data) {
        });*/
        
        
        
 $scope.monthList = [];
        
        var month = {};
        month.id = '1';
        month.text = 'JAN';
        $scope.monthList.push(month);
        month = {};
        month.id = '2';
        month.text = 'FEB';
        $scope.monthList.push(month);
        month = {};
        month.id = '3';
        month.text = 'MAR';
        $scope.monthList.push(month);
        month = {};
        month.id = '4';
        month.text = 'APR';
        $scope.monthList.push(month);
        month = {};
        month.id = '5';
        month.text = 'MAY';
        $scope.monthList.push(month);
        month = {};
        month.id = '6';
        month.text = 'JUN';
        $scope.monthList.push(month);
        month = {};
        month.id = '7';
        month.text = 'JUL';
        $scope.monthList.push(month);
        month = {};
        month.id = '8';
        month.text = 'AUG';
        $scope.monthList.push(month);
        month = {};
        month.id = '9';
        month.text = 'SEP';
        $scope.monthList.push(month);
        month = {};
        month.id = '10';
        month.text = 'OCT';
        $scope.monthList.push(month);
        month = {};
        month.id = '11';
        month.text = 'NOV';
        $scope.monthList.push(month);
        month = {};
        month.id = '12';
        month.text = 'DEC';
        $scope.monthList.push(month);//{
           
            
            $timeout(function() { 
                
                $("#txtmonth").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                      var groupCodes = "";
                      var month = "";
                      if($scope.pl.monthobj.length>0){
                          angular.forEach($scope.pl.monthobj, function (item, key) {
                              debugger;
                              if($scope.pl.monthobj.length>0){
                                  debugger;
                                  if($scope.pl.monthobj[key]!=undefined){
                                      
                                      var companyCode = item;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item;
                                      }else{
                                          groupCodes +=","+ item;
                                      }       
                                      $scope.pl.month = groupCodes;
                                      $scope.sectorweek();
                                      $scope.vessel();
                                  }                             
                              }                              
                          });
                      }else{
                          $scope.pl.month = '';
                      }
                      console.log($scope.pl.month);
                    }
                  });
                $("#txtmonth").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
            
            
         
         
           
           
            
         //   $scope.$watchCollection('pl.year', function(newValue, oldValue) {
            $http.get('app/profitlossstate/getWeeklist').success(function(data) {
                $scope.weeklist = data;
            
              $timeout(function() { 
                
                $("#txtweek").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        debugger;
                      var groupCodes = "";
                      if($scope.pl.weekobj.length>0){
                          angular.forEach($scope.pl.weekobj, function (item, key) {
                              debugger;
                              if($scope.pl.weekobj.length>0){
                                  debugger;
                                  if($scope.pl.weekobj[key]!=undefined){
                                      
                                      var companyCode = item;
                                      
                                      if(groupCodes==""){
                                          groupCodes = item;
                                      }else{
                                          groupCodes +=","+ item;
                                      }       
                                      $scope.pl.week = groupCodes;
                                      $scope.sectorweek();
                                      $scope.vessel();
                                  }                             
                              }                              
                          });
                      }else{
                          $scope.pl.week = '';
                      }
                      console.log($scope.pl.week);
                    }
                  });
                $("#txtweek").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                
                }, 2, false);
             
              
            }).error(function(data) {
            });
            
            $scope.sectorweek = function(){
                
                $http.post('app/profitlossstate/getSectorlist',$scope.pl).success(function(data) {
                    $scope.sectorlist = data;
                    $scope.pl.sectorobj=[];
                    angular.forEach($scope.sectorlist, function(bean, idx) {                           

                        
                        //$scope.pl.sectorobj.push($scope.sectorlist[idx].id);
                        
                    });
                   
                    
                    $("#textsector").multiselect({
                        maxHeight: 200,   
                        includeSelectAllOption: true,
                        disableIfEmpty: true,
                        enableCaseInsensitiveFiltering: true,
                        selectAll : true,
                        onDropdownHide: function (event) {
                               
                        }
                      });
                    
                    
                    var groupCodes = "";
                    if($scope.pl.sectorobj.length>0){
                        angular.forEach($scope.pl.sectorobj, function (item, key) {
                            debugger;
                            if($scope.pl.sectorobj.length>0){
                                debugger;
                                if($scope.pl.sectorobj[key]!=undefined){
                                    
                                    var companyCode = item;
                                    
                                    if(groupCodes==""){
                                        groupCodes = item;
                                    }else{
                                        groupCodes +=","+ item;
                                    }       
                                    $scope.pl.sector = groupCodes;
                                }                             
                            }                              
                        });
                    }else{
                        $scope.pl.sector = '';
                    }
               //     var companyList = [];
                    $timeout(function() {
                        
                        $('#textsector').multiselect('deselectAll', true);
                        $('#textsector').multiselect('updateButtonText');
                        $("#textsector").multiselect('rebuild');
                    
                    },2, false);
                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                
                }).error(function(data) {
                });
                
                
            }
            $scope.vessel = function(){
            $http.post('app/profitlossstate/getVesselList',$scope.pl).success(function(data) {
                $scope.companyGroupList = data;
               
       //     }
        });
            }
            
            
            $scope.$watch('pl.weekobj', function(newValue,oldValue) {
                if(newValue!='' && newValue!=undefined){
                    for(var i=0; i<newValue.length;i++){
                        if(i==0){
                          var groupcode5=newValue[0];
                          var groupcode6=newValue[0];
                          var groupcode7=newValue[0];
                        }
                        var groupcode4=newValue[i];
                        
                        var groupcode=parseInt(groupcode4);
                        var groupcode1=parseInt(groupcode4);
                        var groupcode3=parseInt(groupcode5);
                        var groupcode6=parseInt(groupcode6);
                        
                        
                        /*if(groupcode7==groupcode1){
                            var groupcode8=0;
                        }*/
                    if(groupcode3==groupcode1){
                        
                        groupcode3=groupcode3+0;
                       // groupcode8=groupcode3+0;
                            
                    }else{
                        groupcode=groupcode3+1;
                        groupcode5=groupcode;
                       // groupcode8=groupcode;
                    }
                   
                    
                        if(groupcode!=groupcode1){
                            logger.logError("Please select the continue week");
                            $scope.pl.weekobj=[];
                            $scope.pl.week = '';
                            $scope.pl.sector = '';
                            $scope.cleardata('txtweek');
                            $scope.cleardata('textsector');
                        }
                            
                    }
                                    
                }
                
                
                
                
            });
            
            
            
            $scope.$watch('pl.monthobj', function(newValue,oldValue) {
                if(newValue!='' && newValue!=undefined){
                    for(var i=0; i<newValue.length;i++){
                        if(i==0){
                          var groupcode5=newValue[0];
                          var groupcode6=newValue[0];
                          var groupcode7=newValue[0];
                        }
                        var groupcode4=newValue[i];
                        
                        var groupcode=parseInt(groupcode4);
                        var groupcode1=parseInt(groupcode4);
                        var groupcode3=parseInt(groupcode5);
                        var groupcode6=parseInt(groupcode6);
                        
                        
                        /*if(groupcode7==groupcode1){
                            var groupcode8=0;
                        }*/
                    if(groupcode3==groupcode1){
                        
                        groupcode3=groupcode3+0;
                       // groupcode8=groupcode3+0;
                            
                    }else{
                        groupcode=groupcode3+1;
                        groupcode5=groupcode;
                       // groupcode8=groupcode;
                    }
                    
                    
                    
                    
                   
                    
                        if(groupcode!=groupcode1){
                            logger.logError("Please select the continue month");
                            $scope.pl.monthobj='';
                            $scope.pl.month='';
                            $scope.pl.sector = '';
                            $scope.pl.sectorobj='';
                            $scope.cleardata('txtmonth');
                            $scope.cleardata('textsector');
                            
                        }
                        
                        
                        
                       
                        
                      
                        
                    }
               
               
                
                }
                
                
            });
            
           
            
          //  });
           
            var value=$scope.pl.monthobj;
            var value=$scope.pl.weekobj;
            var value=$scope.pl.objGroupCodes;
        /*    if(value!=''){
            $http.get('app/profitlossstate/getSectorlist?value='+value).success(function(data) {
                $scope.sectorlist = data;
            
              $timeout(function() { 
                  
                  $("#textsector").multiselect({
                      maxHeight: 400,
                      includeSelectAllOption: true,
                      selectAllText: 'Select All',
                      enableFiltering: true,
                      enableCaseInsensitiveFiltering: true,
                      filterPlaceholder: 'Search',
                      onChange: function(element, checked) {
                          debugger;
                        var groupCodes = "";
                        if($scope.pl.sectorobj.length>0){
                            angular.forEach($scope.pl.sectorobj, function (item, key) {
                                debugger;
                                if($scope.pl.sectorobj.length>0){
                                    debugger;
                                    if($scope.pl.sectorobj[key]!=undefined){
                                        
                                        var companyCode = item;
                                        
                                        if(groupCodes==""){
                                            groupCodes = item;
                                        }else{
                                            groupCodes +=","+ item;
                                        }       
                                        $scope.pl.sector = groupCodes;
                                    }                             
                                }                              
                            });
                        }else{
                            $scope.pl.sector = '';
                        }
                        console.log($scope.pl.sector);
                      }
                    });
                  $("#textsector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                  
                  }, 2, false);
            }).error(function(data) {
            });
            }else{*/
                $http.get('app/profitlossstate/getSectorlistall').success(function(data) {
                    $scope.sectorlist = [];
                
                  $timeout(function() { 
                      
                      $("#textsector").multiselect({
                          maxHeight: 400,
                          includeSelectAllOption: true,
                          selectAllText: 'Select All',
                          enableFiltering: true,
                          enableCaseInsensitiveFiltering: true,
                          filterPlaceholder: 'Search',
                          onChange: function(element, checked) {
                              debugger;
                            var groupCodes = "";
                            if($scope.pl.sectorobj.length>0){
                                angular.forEach($scope.pl.sectorobj, function (item, key) {
                                    debugger;
                                    if($scope.pl.sectorobj.length>0){
                                        debugger;
                                        if($scope.pl.sectorobj[key]!=undefined){
                                            
                                            var companyCode = item;
                                            
                                            if(groupCodes==""){
                                                groupCodes = item;
                                            }else{
                                                groupCodes +=","+ item;
                                            }       
                                            $scope.pl.sector = groupCodes;
                                        }                             
                                    }                              
                                });
                            }else{
                                $scope.pl.sector = '';
                            }
                            console.log($scope.pl.sector);
                          }
                        });
                      $("#textsector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                      
                      }, 2, false);
                }).error(function(data) {
                });  
                
          //  }
              
            
      /*      $scope.$watch('pl.monthobj', function(newValue,oldValue) {
                $http.get('app/profitlossstate/getWeeklistmonthwise?month='+newValue).success(function(data) {
                    if (newValue != '' && newValue != undefined) {
                    $scope.weeklistlist = data;
                    
                    var arr=[];
                    angular.forEach($scope.weeklistlist, function(bean, idx) {                           

                        
                        $scope.pl.weekobj.push($scope.weeklistlist[idx].id);
                        
                    });
                   
                    
                    $("#txtweek").multiselect({
                        maxHeight: 200,   
                        includeSelectAllOption: true,
                        disableIfEmpty: true,
                        enableCaseInsensitiveFiltering: true,
                        selectAll : true,
                        onDropdownHide: function (event) {
                               
                        }
                      });
                    var groupCodes = "";
                    if($scope.pl.weekobj.length>0){
                        angular.forEach($scope.pl.weekobj, function (item, key) {
                            debugger;
                            if($scope.pl.weekobj.length>0){
                                debugger;
                                if($scope.pl.weekobj[key]!=undefined){
                                    
                                    var companyCode = item;
                                    
                                    if(groupCodes==""){
                                        groupCodes = item;
                                    }else{
                                        groupCodes +=","+ item;
                                    }       
                                    $scope.pl.week = groupCodes;
                                }                             
                            }                              
                        });
                    }else{
                        $scope.pl.week = '';
                    }
               //     var companyList = [];
                    $timeout(function() {
                        
                        $('#txtweek').multiselect('deselectAll', true);
                        $('#txtweek').multiselect('updateButtonText');
                        $("#txtweek").multiselect('rebuild');
                    
                    },2, false);
                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                    
                    }else{
                        $scope.cleardata('txtweek');
                        $scope.pl.weekobj=[];
                        $timeout(function() { 
                            
                            $("#txtweek").multiselect({
                                maxHeight: 400,
                                includeSelectAllOption: true,
                                selectAllText: 'Select All',
                                enableFiltering: true,
                                enableCaseInsensitiveFiltering: true,
                                filterPlaceholder: 'Search',
                                onChange: function(element, checked) {
                                    debugger;
                                  var groupCodes = "";
                                  if($scope.pl.weekobj.length>0){
                                      angular.forEach($scope.pl.weekobj, function (item, key) {
                                          debugger;
                                          if($scope.pl.weekobj.length>0){
                                              debugger;
                                              if($scope.pl.weekobj[key]!=undefined){
                                                  
                                                  var companyCode = item;
                                                  
                                                  if(groupCodes==""){
                                                      groupCodes = item;
                                                  }else{
                                                      groupCodes +=","+ item;
                                                  }       
                                                  $scope.pl.week = groupCodes;
                                              }                             
                                          }                              
                                      });
                                  }else{
                                      $scope.pl.week = '';
                                  }
                                  console.log($scope.pl.week);
                                }
                              });
                            $("#txtweek").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                            
                            }, 2, false);
                        
                    }
                    
                    
                }).error(function(data) {
                });
                
            });*/

      /*      $scope.$watch('pl.vesselcode', function(newValue, oldValue) {
            $http.get('app/profitlossstate/getvoyagelist?vesselcode='+$scope.pl.vesselcode).success(function(data) {
                $scope.voyagelist = data;
    
    $timeout(function() { 
        
        $("#textvoyage").multiselect({
            maxHeight: 400,
            includeSelectAllOption: true,
            selectAllText: 'Select All',
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onChange: function(element, checked) {
                debugger;
              var groupCodes = "";
              if($scope.pl.voyobj.length>0){
                  angular.forEach($scope.pl.voyobj, function (item, key) {
                      debugger;
                      if($scope.pl.voyobj.length>0){
                          debugger;
                          if($scope.pl.voyobj[key]!=undefined){
                              
                              var companyCode = item.id;
                              
                              if(groupCodes==""){
                                  groupCodes = item.id;
                              }else{
                                  groupCodes +=","+ item.id;
                              }       
                              $scope.pl.voyage = groupCodes;
                          }                             
                      }                              
                  });
              }else{
                  $scope.pl.voyage = '';
              }
              console.log($scope.pl.voyage);
            }
          });
        $("#textvoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        
        }, 2, false);
            }).error(function(data) {
            });*/
            
            
            $scope.$watch('pl.vesselcode', function(newValue, oldValue) {
                if (newValue != '' && newValue != undefined) {
                    $http.post('app/profitlossstate/getvoyagelist',$scope.pl).success(function(datas) {
                        $scope.voyagelist = datas;
/*                        angular.forEach(datas, function(value, key) {
                            $scope.custList.push(value.id);
                        });*/
                        $timeout(function() {
                            $('#textvoyage').multiselect('deselectAll', false);
                            $('#textvoyage').multiselect('updateButtonText');
                            $("#textvoyage").multiselect('rebuild');

                        }, 2, false);
                    });
                }
            });
            
            $("#textvoyage").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                disableIfEmpty : true,
                enableCaseInsensitiveFiltering : true,
                onDropdownHide : function(event) {

                }
            });
            
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            
           // });
        
        $scope.exportPLExcel = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            var sectorweekcheck=false
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
          /* if($scope.pl.week!="" && $scope.pl.year=="" && $scope.pl.month==""){
               sectorweekcheck=true
           }else{
               sectorweekcheck=false 
           }*/
            
//if(!sectorweekcheck){
            if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
            $http.post('app/profitlossstate/exportPLExcel',$scope.pl).success(function(data) {
                if(data){
                    debugger;
                    $("#PLExport").bind('click', function() {
                    });
                    $('#PLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                }).error(function(datas) {
            });
            }else{
                logger.logError("Please select company");
            }
            
    //    }else{
    //        logger.logError("Please select the Year and Month and Sector");  
   //     } 
            
        
    }
        
    /*    $scope.exportPLsectorcompExcel = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            var sectorweekcheck=false
            var sectorcountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                    
                
                }else{
                    
                    if(sectorcountcheck==''){
                        if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
                        $http.post('app/profitlossstate/exportPLsectorcompExcel',$scope.pl).success(function(data) {
                            if(data){
                                debugger;
                                $("#PLExport").bind('click', function() {
                                });
                                $('#PLExport').simulateClick('click');
                                logger.logSuccess("Exported successfully!");
                            }else{
                                logger.logSuccess("Failed to export");
                            }
                            }).error(function(datas) {
                        });
                        }else{
                            logger.logError("Please select company");
                        }
                        }
              
                }
                
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
            
        
            
      
          
            
    //    }else{
    //        logger.logError("Please select the Year and Month and Sector");  
   //     } 
            
        
    }*/
        
        $scope.exportPLsectorcompExcel = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            var sectorweekcheck=false
            var sectorcountcheck="";
            var sectoracountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                }
                    else if($scope.companyCodes.length>1|| $scope.pl.objGroupCodes.length>1|| $scope.pl.monthobj.length>1){
                        
                        logger.logError("Please select only one month and company and year to check.");
                        $scope.resetData()
                        } 
                
              else if(datas.messgage==''){
                    $http.post('app/profitlossstate/countcheckaccount',$scope.pl).success(function(data) {
                        if(data.messgage!=''){
                            logger.logError(data.messgage);
                            sectoracountcheck=data.messgage;
                        }else{
                            
                            if(sectorcountcheck=='' && sectoracountcheck==''){
                                if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
                                $http.post('app/profitlossstate/exportPLsectorcompExcel',$scope.pl).success(function(data) {
                                    if(data){
                                        debugger;
                                        $("#PLExport").bind('click', function() {
                                        });
                                        $('#PLExport').simulateClick('click');
                                        logger.logSuccess("Exported successfully!");
                                    }else{
                                        logger.logSuccess("Failed to export");
                                    }
                                    }).error(function(datas) {
                                });
                                }else{
                                    logger.logError("Please select company");
                                }
                                }
                      
                        }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                });
                    
                }
                
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
    }
        //Sectorwise Separate Cumulative Report Start //
        
        $scope.exportPLsectorcompExcelCumulative = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            var sectorweekcheck=false
            var sectorcountcheck="";
            var sectoracountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                    
                
                }
                else if($scope.companyCodes.length>1|| $scope.pl.objGroupCodes.length>1|| $scope.pl.monthobj.length>1){
                    
                    logger.logError("Please select only one month and company and year to check.");
                    $scope.resetData()
                    } 
                
                else if(datas.messgage==''){
                    $http.post('app/profitlossstate/countcheckaccount',$scope.pl).success(function(data) {
                        if(data.messgage!=''){
                            logger.logError(data.messgage);
                            sectoracountcheck=data.messgage;
                        }
                     else{
                            
                            if(sectorcountcheck=='' && sectoracountcheck==''){
                                if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
                                $http.post('app/profitlossstate/exportPLsectorcompExcelCumulative',$scope.pl).success(function(data) {
                                    if(data){
                                        debugger;
                                        $("#PLCumulative").bind('click', function() {
                                        });
                                        $('#PLCumulative').simulateClick('click');
                                        logger.logSuccess("Exported successfully!");
                                    }else{
                                        logger.logSuccess("Failed to export");
                                    }
                                    }).error(function(datas) {
                                });
                                }else{
                                    logger.logError("Please select company");
                                }
                                }
                      
                        }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                });
                    
                }
                
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
    }
        
        //Sectorwise Separate Cumulative Report End//
        
        
        
        $scope.viewPLExcel = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            var sectorweekcheck=false
            var sectorcountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                    
                
                }else{
                    if(sectorcountcheck==''){
                        if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
                            
                            $http.post('app/profitlossstate/viewPLcompExcel',$scope.pl).success(function(datas) {
                                
                                    $scope.volumeList = datas.volumetues; 
                                    $scope.headers = datas.headers;
                                    $scope.incomeList = datas.income; 
                                    $scope.expenseList = datas.expense;
                                    $scope.totalIncome = datas.incomeTotal;
                                    $scope.totalExpense = datas.expenseTotal;
                                    $scope.sectorwise = datas.sectorwise;
                                    $scope.monthwise = datas.monthwiseTotal;
                                    $scope.priorDetails = datas.priorDetails;
                                    $scope.viewFinalTotal = datas.viewFinalTotal;
                                    $scope.sectorview=true;
                               
                               }).error(function(datas) {
                                   logger.logError("Error Please Try Again");
                           });
                        }else{
                            logger.logError("Please select company");
                        }
                        }
                }
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
            
            
        
      
            
            
         
            
    //    }else{
    //        logger.logError("Please select the Year and Month and Sector");  
   //     } 
            
        
    }
        
        
        $scope.exportPLExcelvoyagewise = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            
            var voyageweekcheck=false
            
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
         /*   if($scope.pl.week!="" && $scope.pl.year=="" && $scope.pl.month==""){
                voyageweekcheck=true
            }else{
                voyageweekcheck=false 
            }*/
            
            if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){
            $http.post('app/profitlossstate/exportPLExcelvoyage',$scope.pl).success(function(data) {
                if(data){
                    debugger;
                    $("#PLExport").bind('click', function() {
                    });
                    $('#PLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                }).error(function(datas) {
            });
            }else{
                logger.logError("Please select company");
            }
       
    //        }else{
   //             logger.logError("Please select the Year and Month and Voyage");  
    //        } 
            
            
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
        
        
 /*       $scope.exportPLExcelvoyagewisecomp = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            
            var voyageweekcheck=false
            var sectorcountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                }else{
                    if(sectorcountcheck==''){
                        if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){   
                        $http.post('app/profitlossstate/exportPLExcelvoyagewise',$scope.pl).success(function(data) {
                            if(data){
                                debugger;
                                $("#PLExportcomp").bind('click', function() {
                                });
                                $('#PLExportcomp').simulateClick('click');
                                logger.logSuccess("Exported successfully!");
                            }else{
                                logger.logSuccess("Failed to export");
                            }
                            }).error(function(datas) {
                        });
                        }else{
                            logger.logError("Please select company");
                        }
                        
                    }
                }
                
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
            
       
       
    //        }else{
   //             logger.logError("Please select the Year and Month and Voyage");  
    //        } 
            
            
        }*/
        
        
        $scope.exportPLExcelvoyagewisecomp = function(){
            $scope.pl.fromDate = $('#fromDate').val();
            $scope.pl.toDate = $('#toDate').val();
            
            if($scope.pl.voyobj!=undefined){
            if($scope.pl.voyobj.length>0){
                $scope.pl.voyage=$scope.pl.voyobj.join(",");
            }
            }
            
            var voyageweekcheck=false
            var sectorcountcheck="";
            
            if($scope.companyCodes!=null && $scope.companyCodes!=undefined){
            if($scope.companyCodes.length>0){
                $scope.pl.company=$scope.companyCodes.join(",");
            }
            }
            
            $http.post('app/profitlossstate/countcheck',$scope.pl).success(function(datas) {
                if(datas.messgage!=''){
                    logger.logError(datas.messgage);
                    sectorcountcheck=datas.messgage;
                }else if(datas.messgage==''){
                    $http.post('app/profitlossstate/countcheckaccountvoyage',$scope.pl).success(function(data) {
                        if(data.messgage!=''){
                            logger.logError(data.messgage);
                            sectoracountcheck=data.messgage;
                        }else{
                    if(sectorcountcheck==''){
                        if($scope.pl.company!='' && $scope.pl.company!=null && $scope.pl.company!=undefined){   
                        $http.post('app/profitlossstate/exportPLExcelvoyagewise',$scope.pl).success(function(data) {
                            if(data){
                                debugger;
                                $("#PLExportcomp").bind('click', function() {
                                });
                                $('#PLExportcomp').simulateClick('click');
                                logger.logSuccess("Exported successfully!");
                            }else{
                                logger.logSuccess("Failed to export");
                            }
                            }).error(function(datas) {
                        });
                        }else{
                            logger.logError("Please select company");
                        }
                        
                    }
                }
                
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                });
                    
                }
                        
                
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
        });
            
       
       
    //        }else{
   //             logger.logError("Please select the Year and Month and Voyage");  
    //        } 
            
            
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
        
        
        
        $scope.approvedt = function() {
                  
                ngDialog.open({
                    scope : $scope,
                    template : 'views/finance/transaction/profitandlossapprovepage',
                    controller : $controller('profitandlossstateCtrl', {
                        $scope : $scope,
                        sVoucherNo: $scope.pl.month,
                        years: $scope.pl.year,
                        companycodes:$scope.companyCodes,
                        screenName: 'arreceipt'
                    }),
                    className : 'ngdialog-theme-plain',
                    showClose : false,
                    closeByDocument : false,
                    closeByEscape : false,
                    preCloseCallback : $scope.getList
                });
            
              
        };
        
        
        app.controller('profitandlossstateCtrl', function($scope, $http,ngDialog,logger,$location,sVoucherNo,years,companycodes,screenName,$timeout) {
           $scope.cbrcptReverseObj = {cbReceiptDate:'', voucherNo:'',month:'',year:'',monthndyear:'',company:'',compname:'',monthname:''};
           /*   $scope.screenNames = screenName;
            
                $timeout(function() {
                    $("#cbRcptReverse_Date").datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime: false
                    });
                 }, 1000);
                
                $("#cbRcptReverse_Date").on("dp.change", function(e) {
                    $scope.cbrcptReverseObj.cbReceiptDate = $('#txtcbRcptReverseDate').val();
                });
                
                $timeout(function() {
                    $("#txtcbRcptReverseDate").datetimepicker({
                        minDate: "01/01/2016",
                        format : 'DD/MM/YYYY',
                        pickTime: false
                    });
                 }, 1000);
                
                $("#txtcbRcptReverseDate").on("dp.change", function(e) {
                    $scope.cbrcptReverseObj.cbReceiptDate = $('#txtcbRcptReverseDate').val();
                });
            
            $scope.getCurrentDate = function(){
                var today = new Date();
                var dd = today.getDate();
                var mm = today.getMonth() + 1;

                var yyyy = today.getFullYear();
                if (dd < 10) { dd = '0' + dd }
                if (mm < 10) { mm = '0' + mm }
                var today = dd + '/' + mm + '/' + yyyy;
                $scope.cbrcptReverseObj.cbReceiptDate = today;
            }
            $scope.getCurrentDate();
            
            $scope.cbrcptReverseObj.voucherNo = sVoucherNo;
            
            $scope.$watch('cbrcptReverseObj.cbReceiptDate', function(value, oldValue) {
                if (value != '' && value != undefined) {
                    var res = value.split("/");
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year "+ res[2]);
                            $scope.cbrcptReverseObj.cbReceiptDate = '';
                        }
                    })
                }
            });   */
           var comp
           if(companycodes!=null && companycodes!=undefined){
               if(companycodes.length>0){
                   $scope.cbrcptReverseObj.company=companycodes.join(",");
               }
               }
            
            $scope.monthList
            $scope.yearList
            $scope.companyList
            var monthno=sVoucherNo.split(',');
            $scope.cbrcptReverseObj.month=sVoucherNo;
            var comp1=$scope.cbrcptReverseObj.company.split(',');
            for(var i=0;i<$scope.monthList.length;i++){
            
                for(var j=0;j<monthno.length;j++){
                    if(monthno[j]==$scope.monthList[i].id){
                        $scope.cbrcptReverseObj.monthname = $scope.cbrcptReverseObj.monthname +","+$scope.monthList[i].text;
                }
                
            }
            }
            
            
            for(var i=0;i<$scope.yearList.length;i++){
                if(years==$scope.yearList[i].id){
                    $scope.cbrcptReverseObj.year=$scope.yearList[i].text;
                }
                }
            
            for(var i=0;i<$scope.companyList.length;i++){
                
                for(var j=0;j<$scope.cbrcptReverseObj.company.length;j++){
                    if(comp1[j]==$scope.companyList[i].id){
                        $scope.cbrcptReverseObj.compname = $scope.cbrcptReverseObj.compname +","+$scope.companyList[i].text;
                }
                
            }
            }
            
        
            $scope.cbrcptReverseObj.monthndyear=$scope.cbrcptReverseObj.monthname+'-'+$scope.cbrcptReverseObj.year;
            console.log($scope.cbrcptReverseObj.monthndyear);
            console.log($scope.cbrcptReverseObj.company);
            $scope.approveConfirm = function(){
               
                    
                        $http.post('app/profitlossstate/closeaccount',$scope.cbrcptReverseObj).success(function(datas) {
                            
                           
                            
                            if (datas.success == false) {
                                logger.logError(datas.errors);
                            }
                            else if (datas.success==true) {
                                logger.logSuccess("Accounting Period Closed Successfully!");
                                ngDialog.close();
                            }
                      
                            }).error(function(datas) {
                        });
                    
                
            }
            $scope.closeLPOReverseDialog = function() {
                ngDialog.close();
             };
        });
        
        $scope.populateProfitAndLossGrid = function(cListData){
            debugger;
            $("#plReportGrid").jqGrid({
                data: cListData,
                datatype: "local",
                multiboxonly: true,
                autowidth: true,
                height: '100%',
                rowList: [10,20,30],
                multiselect: true,
                loadonce: true,
                gridview:true,
                colNames:['Group Head Code','Group Head Name','Debit','Credit'],
                colModel:[
                          {name:'groupHeadCode',index:'groupHeadCode', width:350, align:"left",searchoptions:{sopt:['cn']}},
                          {name:'groupHeadName',index:'groupHeadName', width:500, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                          {name:'debitAmount',index:'debitAmount', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'creditAmount',index:'creditAmount', width:350, searchoptions:{sopt:['cn']},hidden:false}
                          ],
                pager: "#plReportGridPage",
                viewrecords: true,
                //caption: 'Profit And Loss List',
                ignoreCase: true,
                subGrid: true,
                subGridOptions: {
                    "plusicon" : 'ui-icon-plus',
                    "minusicon" : 'ui-icon-minus'/*
                    "openicon" : 'fa fa-plus-circle',
                    "reloadOnExpand" : true*/
                },
                

                footerrow: true,

                subGridRowExpanded: function(subgrid_id, row_id) {
                    var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                    pager_id = "p_"+subgrid_table_id;
                    var rowData = jQuery('#plReportGrid').jqGrid ('getRowData', row_id);
                    console.log("rowData:::::::::::SUB GRID::::::::");
                    console.log(rowData);
                    if(rowData.groupHeadCode == 'E')
                        $scope.pl.groupHeadCode='600%'
                    else
                        $scope.pl.groupHeadCode='400%'
                    $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                    $http.post('app/profitloss/generatePLReportDtl',$scope.pl).success(function(dtlData) {
                        debugger;
                        $("#"+subgrid_table_id).jqGrid({
                            datatype: "local",
                            data: dtlData,
                            colNames:['Sub group Code','Sub group Name','Debit','Credit'],
                            colModel:[
                                {name:'groupHeadCode',index:'groupHeadCode', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                {name:'groupHeadName',index:'groupHeadName', width:150, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                {name:'debitAmount',index:'debitAmount', width:50, searchoptions:{sopt:['cn']},hidden:false},
                                {name:'creditAmount',index:'creditAmount', width:50, searchoptions:{sopt:['cn']},hidden:false}
                            ],
                            autowidth: true,
                            height: '100%',
                            pager: pager_id,
                            sortname: 'num',
                            sortorder: "asc",
                            subGrid: true,
                            subGridOptions: {
                                "plusicon" : 'ui-icon-plus',
                                "minusicon" : 'ui-icon-minus'/*
                                "openicon" : 'fa fa-plus-circle',
                                "reloadOnExpand" : true*/
                            },
                          
                            subGridRowExpanded: function(subgridah_id, rowah_id) {
                                debugger;
                                var subgridah_table_id, pagerah_id; subgridah_table_id = subgridah_id+"_t";
                                pagerah_id = "p_"+subgridah_table_id;
                                var rowData = jQuery('#'+subgrid_table_id).jqGrid ('getRowData', rowah_id);
                                console.log("rowData:::::::::::AH SUB GRID::::::::");
                                console.log(rowData);
                                $scope.pl.groupHeadCode=rowData.groupHeadCode;
                                console.log($scope.pl);
                                $("#"+subgridah_id).html("<table id='"+subgridah_table_id+"' class='scroll'></table><div id='"+pagerah_id+"' class='scroll'></div>");
                                $http.post('app/profitloss/generatePLReportAHDtl',$scope.pl).success(function(dtlahData) {
                                    debugger;
                                    $("#"+subgridah_table_id).jqGrid({
                                        datatype: "local",
                                        data: dtlahData,
                                        colNames:['Account Head Code','Account Head Name','Debit','Credit'],
                                        colModel:[
                                            {name:'groupHeadCode',index:'groupHeadCode', width:50, align:"left",searchoptions:{sopt:['cn']}},
                                            {name:'groupHeadName',index:'groupHeadName', width:150, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                                            {name:'debitAmount',index:'debitAmount', width:50, searchoptions:{sopt:['cn']},hidden:false},
                                            {name:'creditAmount',index:'creditAmount', width:50, searchoptions:{sopt:['cn']},hidden:false}
                                        ],
                                        autowidth: true,
                                        height: '100%',
                                        pager: pager_id,
                                        sortname: 'num',
                                        sortorder: "asc", });                                  
                                    }).error(function(dtlData) {
                                });
                             }                      
                        });
                        
                        
                        }).error(function(dtlData) {
                    });
                 }
            });
            
        }
    });


