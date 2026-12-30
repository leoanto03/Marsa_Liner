'use strict';
app.controller('digitalLibCtrl', function($scope, $window, $rootScope, $location, $http, logger,
        $log, ngDialog, $modal,$state, utilsService,$timeout,toaster,validationService,$compile) {

    $scope.library={
            menuName :'',
            menuId :'',
            subMenuId :'',
            subMenuName :''

    };
    $scope.edit =false;
    $scope.saveType='';
    $scope.menu='';
    $scope.masterMenu=[];
    $scope.subMenu=[];

    $scope.deleteFolder = function(folderId) {
        ngDialog.openConfirm().then(function() {
            $http.get('hrms/master/digitalLibrary/deleteFolder?folderId='+folderId).success(function(response) {
                if (response.success == true) {
                    logger.logSuccess("Deleted successfully!");
                } else {
                    if (response.message != '') {
                        logger.logError(response.message);
                    }
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        });
    };


    $scope.folderSubMenuCreation =function(menuId){
        var submenu="";
        $http.get('hrms/master/digitalLibrary/getSubMenuList?accId='+menuId).success(function(data) {
            if (data != undefined) {
                submenu = data;
            } else {
                logger.logError(response.message);
            }
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
        return submenu;
    };

    $scope.folderSubMenu =function(masterMenuId){
        $scope.getFilesAvail(masterMenuId);
        var shtml="";
        $.ajax({
            type: "POST",
            url: "hrms/master/digitalLibrary/getSubMenuList?accId="+masterMenuId,
            data: "",
            async: false,
            contentType: false,
            processData: false,
            success: function(response) {
                var data = response.subMenuList;

            if(data != undefined){
                var jsonList ={"table":data};
                for (var i = 0; i < jsonList.table.length; i++){
                    var imgPath = 'img/folder-icon.png';
                    var txtStyle = 'padding-left: 10px; word-wrap: break-word;';
                    var imgStyle = 'padding-left: 10px; padding-top: 10px; width: 90px;';
                    var divStyle ='height: 120px; border-bottom: 1px; border-bottom-color: black; float: left; width: 24%';
                    var folderId = jsonList.table[i].subMenuId;
                    var folderName = jsonList.table[i].subMenuName;
                    var fnCall = 'getMenuValues('+folderId+'); $event.stopPropagation()';

                    shtml+="<div style='"+divStyle+"'>" +
                                "<a data-ng-click='"+fnCall+"'><img src='"+ imgPath +"' style='"+imgStyle+"' id='"+folderId+"'></a>" +
                                "<br><span style='"+txtStyle+"'>" + folderName + "</span>" +
                            "</div>";

                }

            }
            }
        });

        $("#mastermenu").html($compile(shtml)($scope));

    };

    $scope.getMenuValues=function(menuVal){
        $scope.folderSubMenu(menuVal);
        $scope.getFilesAvail(menuVal);
    };

    $scope.fileUploadPopup=function(){
        debugger;
        ngDialog.open({
            template : 'fileModal',
            scope :$scope
        });
    };

    $scope.fileUploadData='';
    $scope.fileOnChange=function(element){
        $scope.fileUploadData = element.files[0];

        console.log("$scope.fileUploadData ::::::On change::::::::");
        console.log(element.files[0]);
    }

    $scope.uploadFile =function(){
        debugger;
        ngDialog.close();
        var frmData=new FormData();
        frmData.append("file",$scope.fileUploadData);
        frmData.append("menuId",$scope.library.menuId);

        $.ajax({
            type : "POST",
            url : "hrms/master/digitalLibrary/dlFileUpload",
            data : frmData,
            async: false,
            contentType: false,
            processData: false,
           success:  function(result) {
               logger.logSuccess("File Uploaded successfully!");
            }
     });
    };

    var copyFile="",cutFile='';
    $scope.pasteFile =function(fileName,menuId){
        debugger;
        $.ajax({
            type: "POST",
            url: "hrms/master/digitalLibrary/pasteFiles?menuId="+menuId+"&fileName="+fileName,
            data: "",
            async: false,
            contentType: false,
            processData: false,
            success: function(response) {

                if (response) {
                    $state.go("app.hrms.master.digitalLibrary.list");
                }else{
                }
            }
        });
    };

    $rootScope.cancelDialog = function() {
        ngDialog.close();
     };

     function endsWith(str, suffix) {
         return str.indexOf(suffix, str.length - suffix.length) !== -1;
     }

     $scope.cutFiles = function(fileId){
         $http.get('hrms/master/digitalLibrary/deleteFolder?folderId='+fileId).success(function(response) {
             if (response.success == true) {
                 $state.go("app.hrms.master.digitalLibrary.list");
             }
         }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
     }

     $scope.deleteFile = function(fileId){
         ngDialog.openConfirm().then(function() {
             $http.get('hrms/master/digitalLibrary/deleteFolder?folderId='+fileId).success(function(response) {
                 if (response.success == true) {
                     logger.logSuccess("Deleted successfully!");
                     $state.go("app.hrms.master.digitalLibrary.list");
                 } else {
                     if (response.message != '') {
                         logger.logError(response.message);
                     }
                 }
             }).error(function(result) {
                 logger.logError("Error Please Try Again");
             });
         });
     }

     $scope.getFilesAvail = function(subMenuId){
         var data="";
         $.ajax({
             type: "POST",
             url: "hrms/master/digitalLibrary/getFilesAvail?menuId="+subMenuId,
             data: "",
             async: false,
             contentType: false,
             processData: false,
             success: function(response) {
                 data = response.fileList;
             }
         });

          var shtml="";
          if(data != undefined){
                 $.each(data, function() {
                     debugger;
                     var path = this.filePath;
                     alert(path);
                     var fileId = this.menuId;
                     var fileName = this.fileName;
                     var imgPath = 'img/pdfImg.png';
                     var imgPath1 = 'images/excel.png';
                     var divStyle ='height: 130px;border-bottom: 1px;border-bottom-color: black; float: left; width: 24%;';
                     var styl1 = 'width: 80px; padding-bottom: 5px;';
                     var wrapTxt = 'word-wrap: break-word; ';
                     var target= "_blank";

                     if(endsWith(path,'xls') || endsWith(path , 'xlsx'))
                          shtml+="<div style='"+divStyle+"'><a href = '"+ path +"'target='"+target+"'><img src='"+ imgPath1 +"'style='"+styl1+"'id='"+fileId+"'><br><span style='"+wrapTxt+"'>" + fileName + "</span></a></div>";
                     else
                          shtml+="<div style='"+divStyle+"'><a href = '"+ path +"'target='"+target+"'><img src='"+ imgPath +"'style='"+styl1+"'id='"+fileId+"'><br><span style='"+wrapTxt+"'>" + fileName + "</span></a></div>";

                     $(function(){
                         $.contextMenu({
                             selector: '#'+fileId,
                             callback: function(key, options) {
                                 var m = "clicked: " + key;
                                 window.console && console.log(m) || alert(m);
                             },
                             items: {
                                 "copyFile": {
                                     name: "Copy",
                                     icon: "copy",
                                     callback: function(){
                                         copyFile = path;
                                         return true;
                                     }
                                 },
                                 "cutFile": {
                                     name: "Cut",
                                     icon: "cut",
                                     callback: function(){
                                         cutFile = path;
                                         $scope.cutFiles(fileId);
                                         return true;
                                     }
                                 },
                                 "delete": {
                                         name: "Delete",
                                         icon: "delete",
                                         callback: function(){
                                             $scope.deleteFile(fileId);
                                             return true;
                                         }
                                     }
                                 }
                             });
                         });
                 });
          }

         $('#mastermenu').append(shtml);
      }

    $scope.fetchSubMenus =function(folderId){
        var wrapTxt = 'word-wrap: break-word;',subMenuStr='',data=[];
        $.ajax({
            type: "POST",
            url: "hrms/master/digitalLibrary/getSubMenuList?accId="+folderId,
            data: "",
            async: false,
            contentType: false,
            processData: false,
            success: function(response) {
                data = response.subMenuList;
                if(data!=undefined && data!='')
                {
                    $.each(data, function() {
                        var val=this.subMenuId;
                        var name=this.subMenuName;
                        var fnView = 'getMenuValues('+val+'); $event.stopPropagation()';

                        subMenuStr+="<li class=\'parent\' id='"+this.subMenuId+"s' data-ng-click='"+fnView+"' ><a style='"+wrapTxt+"'>"+this.subMenuName+'</a>';
                        var sche=$scope.fetchSubMenus(this.subMenuId);
                        subMenuStr+=sche.replace('undefined', '')+'</li>';

                     $.contextMenu({
                         selector: '#'+this.subMenuId+'s'   ,
                         callback: function(key, options) {
                             var m = "clicked: " + key;
                             window.console && console.log(m) || alert(m);
                         },
                         items: {
                              "addNew": {
                                     name: "Add New Folder ",
                                     icon: "foldr",
                                     callback: function(){
                                         $scope.edit =false;
                                         $scope.saveType ='sub';
                                         $('#addFormDiv').show();
                                         $('#menuFormDiv').hide();
                                         $scope.library.menuId = folderId;

                                     return true;
                                     }
                                 },
                             "addSub": {
                                     name: "Add Sub Folder",
                                      icon: "foldr",
                                     callback: function(){
                                         $scope.edit =false;
                                         $scope.saveType ='sub';
                                         $('#addFormDiv').show();
                                         $('#menuFormDiv').hide();
                                         $scope.library.menuId = val;
                                     return true;
                                     }
                                 },
                             "addFile": {
                                 name: "Add New File",
                                 icon: "add",
                                 callback: function(){
                                     $scope.library.menuId = val;
                                     $scope.fileUploadPopup();
                                     return true;
                                 }
                             },
                             "pasteFile": {
                                 name: "Paste",
                                 icon: "paste",
                                 callback: function(){
                                     debugger;
                                     if(cutFile !='' && cutFile != undefined)
                                         $scope.pasteFile(cutFile,val);
                                     else if(copyFile !='' && copyFile != undefined)
                                         $scope.pasteFile(copyFile,val);

                                     return true;
                                 },
                                 disabled: function() {
                                     if((copyFile =='' || copyFile == undefined) && (cutFile =='' || cutFile == undefined))
                                         return true;
                                 }
                             },
                              "modify": {
                                 name: "Rename",
                                 icon: "modify",
                                 callback: function(){
                                     $scope.edit =true;
                                     $('#addFormDiv').show();
                                     $('#menuFormDiv').hide();
                                     $scope.library.menuId = val;
                                     $scope.library.menuName = name;
                                       return true;
                                       }
                              },
                             "quit": {
                                 name: "Delete",
                                 icon: "delete",
                                 callback: function(){
                                     $scope.deleteFolder(val);
                                   return true;
                                   }
                             }
                         }

                     });
                });
            }
            }
        });
        var subMenu='<ul>'+subMenuStr+'</ul>';
        return subMenu;

    };

    $scope.folderMasterMenu = function(){
        var shtml="";
         if($scope.masterMenu != undefined){
                var jsonList ={"table":$scope.masterMenu};
                for (var i = 0; i < jsonList.table.length; i++){
                    var imgPath = 'img/folder-icon.png';
                    var txtStyle = 'padding-left: 20px; word-wrap: break-word;';
                    var imgStyle = 'padding-left: 10px; padding-top: 10px; width: 90px;';
                    var divStyle ='height: 120px; border-bottom: 1px; border-bottom-color: black; float: left; width: 24%';
                    var folderId = jsonList.table[i].menuId;
                    var folderName = jsonList.table[i].menuName;
                    var fnCall = 'folderSubMenu('+folderId+'); $event.stopPropagation()';

                    shtml+="<div style='"+divStyle+"'>" +
                                "<a data-ng-click='"+fnCall+"'><img src='"+ imgPath +"' style='"+imgStyle+"' id='"+folderId+"'></a>" +
                                "<br><span style='"+txtStyle+"'>" + folderName + "</span>" +
                            "</div>";

                }
         }
         $("#mastermenu").html($compile(shtml)($scope));
    };

    $scope.fetchMenus =function(){
        var wrapTxt = 'word-wrap: break-word;',menuStr="";
        $.ajax({
            type: "POST",
            url: "hrms/master/digitalLibrary/getMenuList",
            data: "",
            async: false,
            success: function(response) {
                var data =response.menuList;
                if(data != undefined){
                    $scope.masterMenu = data;

                    $.each(data, function() {
                        var mId = this.menuId;
                        var mName = this.menuName;
                        var fnFolderView = 'getMenuValues('+mId+'); $event.stopPropagation()';

                        menuStr+="<li class=\'parent\' id='"+this.menuId+"' data-ng-click='"+fnFolderView+"'><a style='"+wrapTxt+"' >"+this.menuName+'</a>';
                        var sche=$scope.fetchSubMenus(this.menuId);
                        menuStr+=sche.replace('undefined', '')+'</li>';

                        $.contextMenu({
                            selector: '#'+this.menuId,
                            callback: function(key, options) {
                                var m = "clicked: " + key;
                                window.console && console.log(m) || alert(m);
                            },
                            items: {
                                 "addNew": {
                                        name: "Add New Folder",
                                        icon: "foldr",
                                        callback: function(){
                                            $scope.edit =false;
                                            $scope.saveType ='main';
                                            $('#addFormDiv').show();
                                            $('#menuFormDiv').hide();

                                        return true;
                                        }
                                    },
                                "addSub": {
                                        name: "Add Sub Folder",
                                         icon: "foldr",
                                        callback: function(){
                                            $scope.edit =false;
                                            $scope.saveType ='sub';
                                            $('#addFormDiv').show();
                                            $('#menuFormDiv').hide();
                                            $scope.library.menuId = mId;

                                        return true;
                                        }
                                    },
                                "addFile": {
                                    name: "Add New File",
                                    icon: "add",
                                    callback: function(){
                                        $scope.library.menuId = mId;
                                        $scope.fileUploadPopup();
                                        return true;
                                    }
                                },
                                 "modify": {
                                    name: "Rename",
                                    icon: "modify",
                                    callback: function(){
                                        $scope.edit =true;
                                        $('#addFormDiv').show();
                                        $('#menuFormDiv').hide();
                                        $scope.library.menuId = mId;
                                        $scope.library.menuName = mName;
                                          return true;
                                          }
                                 },
                                "quit": {
                                    name: "Delete",
                                    icon: "delete",
                                    callback: function(){
                                        $scope.deleteFolder(mId);
                                      return true;
                                      }
                                }
                            }

                        });
                    });
                }
            }
        });

        $scope.folderMasterMenu();
        var menuString='<ul id="1stlevel">'+menuStr+'</ul>';
        return menuString;

    };

    $scope.onloadform =function() {
        $('#addFormDiv').hide();
        $('#menuFormDiv').show();
        var dynHtml=$scope.fetchMenus().replace('undefined', '');

        $('.tree').append($compile(dynHtml)($scope));

        $( '.tree li' ).each( function() {

                if( $( this ).children( 'ul' ).length > 0 ) {
                        $( this ).addClass( 'parent' );
                }

        });

        $( '.tree li.parent > a' ).click( function( ) {
                $( this ).parent().toggleClass( 'active' );
                $( this ).parent().children( 'ul' ).slideToggle( 'fast' );

        });

        $( '#all' ).click( function() {

            $( '.tree li' ).each( function() {
                $( this ).toggleClass( 'active' );
                $( this ).children( 'ul' ).slideToggle( 'fast' );
            });
        });

    };

   $scope.onloadform();

    $scope.save = function() {

        if($scope.edit){
            $http.post('hrms/master/digitalLibrary/update',  $scope.library).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Folder Updated successfully!");
                    $state.go("app.hrms.master.digitalLibrary.list");
                }else{
                    logger.logError("Unable to Update");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }else{
            if($scope.saveType == 'main'){
                $http.post('hrms/master/digitalLibrary/save',  $scope.library).success(function(data) {
                    if (data == true) {
                        logger.logSuccess("Folder Added successfully!");
                        $state.go("app.hrms.master.digitalLibrary.list");
                    }else{
                        logger.logError("Unable to Save");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });
            }else if($scope.saveType == 'sub'){

                $http.post('hrms/master/digitalLibrary/saveSubFolder',  $scope.library).success(function(data) {
                    if (data == true) {
                        logger.logSuccess("Sub Folder Added successfully!");
                        $state.go("app.hrms.master.digitalLibrary.list");
                    }else{
                        logger.logError("Unable to Save");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });

            }
        }

    };
});





