<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-body">
   <form name="fileOverrideForm" method="post" class="form-horizontal" novalidate>
    <div class="row pl2pc pr10pc">
     <div class="col-md-10">
      <div class="alert alert-info">
       <i class="fa fa-info-circle"></i>
       Each file is searched for by name under <b>{{basePath}}</b> and the copy already there is replaced.
       The previous version is kept as a timestamped backup so it can be restored. A file that is not found,
       or that exists in more than one place, is skipped - nothing new is ever created from this screen.
      </div>
     </div>
    </div>
    <div class="row pl2pc pr10pc">
     <div class="col-md-8">
      <div class="form-group">
       <label class="col-md-3 control-label">JS / JSP / CSS Files</label>
       <div class="col-md-9">
        <input type="file" class="form-control" name="overrideFiles" id="overrideFiles" accept=".js,.jsp,.css" multiple
         onchange="angular.element(this).scope().selectFiles(this)" data-ng-disabled="isUploading" />
        <span class="help-block" data-ng-show="selectedFiles.length > 0">{{selectedFiles.length}} file(s) selected.</span>
        <span class="help-block" data-ng-hide="selectedFiles.length > 0">Only .js, .jsp and .css files are accepted. You
         can select more than one.</span>
       </div>
      </div>
     </div>
    </div>
    <div class="row pl2pc pr10pc" data-ng-show="isUploading">
     <div class="col-md-10 col-md-offset-1">
      <span class="help-block"><i class="fa fa-spinner fa-spin"></i> Uploading - please keep this page open.</span>
     </div>
    </div>
    <!-- /row -->
    <div class="form-actions text-center">
     <div class="row">
      <div class="col-md-offset-4 col-md-4">
       <button class="btn btn-success" type="button" data-ng-click="uploadFiles()" data-ng-disabled="isUploading">
        <i class="fa fa-upload"></i>
        Upload &amp; Replace
       </button>
       <button class="btn btn-default" type="button" data-ng-click="resetForm()" data-ng-disabled="isUploading">
        <i class="fa fa-refresh"></i>
        Reset
       </button>
       <a class="btn btn-primary" ui-sref="app.master.userlog.list">
        <i class="fa fa-list"></i>
        User Log
       </a>
      </div>
     </div>
    </div>
   </form>

   <div class="row pl2pc pr10pc" data-ng-show="results.length > 0">
    <div class="col-md-12">
     <table class="table table-bordered b-t b-light">
      <thead>
       <tr>
        <th class="width_20">File</th>
        <th class="width_10">Result</th>
        <th class="width_70">Details</th>
       </tr>
      </thead>
      <tbody>
       <tr data-ng-repeat="item in results">
        <td>{{item.fileName}}</td>
        <td>
         <span class="label label-success" data-ng-show="item.success">Replaced</span>
         <span class="label label-danger" data-ng-hide="item.success">Skipped</span>
        </td>
        <td>
         {{item.message}}
         <div class="text-warning" data-ng-show="item.warning">
          <i class="fa fa-exclamation-triangle"></i> {{item.warning}}
         </div>
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </div>
  </div>
 </div>

 <div class="panel panel-default panel-default-list">
  <div class="panel-heading panel-heading-list font-bold">Override History</div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_15">Date Time</th>
       <th class="width_15">File Name</th>
       <th class="width_30">Target Path</th>
       <th class="width_20">Backup Path</th>
       <th class="width_10">Size</th>
       <th class="width_10">By</th>
       <th class="width_10">IP</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="overriddenFile in fileOverrideLogList">
       <td>{{overriddenFile.uploadedOn}}</td>
       <td>{{overriddenFile.fileName}}</td>
       <td>{{overriddenFile.targetPath}}</td>
       <td>{{overriddenFile.backupPath}}</td>
       <td class="text-right">{{formatFileSize(overriddenFile.fileSize)}}</td>
       <td>{{overriddenFile.uploadedBy}}</td>
       <td>{{overriddenFile.ipAddress}}</td>
      </tr>
      <tr data-ng-hide="fileOverrideLogList.length > 0">
       <td colspan="7" class="text-center">No files have been overridden yet.</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
 </div>
</div>
