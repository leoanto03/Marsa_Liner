<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_30" st-sort="ccName">Cost Center Name</th>
       <th class="sorting width_30" st-sort="type">Cost Type</th>
       <th class="sorting width_30" st-sort="company">Company Code</th>
       <th class="sorting width_30" st-sort="project">Project Id</th>
      </tr>
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objTranslationItem.ccName}}</td>
       <td>{{objTranslationItem.type}}</td>
       <td>{{objTranslationItem.company}}</td>
       <td>{{objTranslationItem.project}}</td>
      </tr>
     </tbody>
    </table>
   </div>
     <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>