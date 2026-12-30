<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<style>
.level_class2 {
 background: #6ca5ee;
 color: #fff;
 font-size: 15px;
 font-weight: bold;
}

.level_class1, .level_class1:hover {
 background: #e58b90;
 color: #fff;
 font-size: 15px;
 font-weight: bold;
}

.level_class3 {
 background: #79c07c;
 color: #fff;
 font-size: 15px;
}
</style>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="wrapper-md">
   <div class="panel panel-default panel-default-form">
    <%@include file="/views/layout/panel-header-form.jsp"%>
    <div class="panel-body">
     <form name="summaryObjensesForm" class="form-horizontal">
          <div class="wrapper-md">
    <div class="panel panel-default">
     <section widget-grid id="widget-grid">
      <div class="row ">
       <article class="col-sm-12">
        <div>
         <div class="" st-table="displayedCollection" st-safe-src="rowCollection">
          <div class="widget-body no-padding ">
           <div class=" ">
            <table class="table table-striped b-t b-light table-hover dataTable no-footer">
             <thead class="dataTables-Main-Head">
              <tr>
             <th class="width_1 text-center">Select</th>
               <th class="width_10 text-center">S No</th>
               <th class="width_20 text-center">Task 1</th>
                   <th class="width_20 text-center">Task 2</th>
               <th class="width_20 text-center">Days</th>
              </tr>
             </thead>
             <tbody class="dataTables-Main-Body">
              <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customerVoyage in displayedCollection track by $index">
                         <td class="width_1 text-center">
                <label class="i-checks m-b-none">
                 <input type="checkbox" name="post[]" ng-model="customerVoyage.checked" class="bulk-delete">
                 <i></i>
                </label>
               </td>
               <td class="width_1 text-center">{{$index+1}}</td>
               <td class="width_20">
                <div class="col-md-6" style="width: 100%">
                <selectivity list=tasklist1 property="customerVoyage.task1id"
         ></selectivity>
         </div>
               </td>
               <td class="width_20">
<selectivity list=tasklist2 property="customerVoyage.task2id"
         ></selectivity>
               </td>
               <td class="width_20">
                <div class="col-md-6" style="width: 100%">
                  <input type="text" class="form-control text-right"
          placeholder="0" ng-model="customerVoyage.days" maxlength="20"
          />
                </div>
               </td>
              </tr>
             </tbody>
            </table>
            <table class="odd table-hover ">
             <tfoot>
              <tr>
               <td class="width_100">
                <button data-ng-click="addRow()" class="btn btn-primary" type="button">
                 <i class="fa fa-plus"></i>
                 Add Row
                </button>
                <button ng-click="deleteAll(displayedCollection)" class="btn btn-danger" type="button">
                 <i class="fa fa-trash-o"></i>
                 Delete Row
                </button>
               </td>
                    
              </tr>
             </tfoot>
            </table>
           </div>
          </div>
         </div>
        </div>
       </article>
      </div>
     </section>
    </div>
   </div>
       </form>
      </div>
      
      <!-- Form Action -->
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12 ">
    
<!--           <button class="btn btn-success" type="button" 
           ng-click="save(wwwreport)">
           <i class="fa fa-search"> </i>
         Save
          </button> -->
              <button class="btn btn-success" type="button"
           ng-click="update(wwwreport)">
           <i class="fa fa-success"> </i>
         Define time 
          </button>
         <button class="btn btn-info" type="reset" type="button"
          class="btn btn-success" ng-click="cancel()">
          <i class="fa fa-undo"> </i>
         Cancel
         </button>
        </div>
       </div>
      </div>
       <div class="panel panel-default panel-default-list" st-table="test" st-safe-src="listdata">
       <div class="panel-body float-left padding-0" style=" margin-left: 156px;">
    <table class="table table-striped  dataTable ">
     <thead class="dataTables-Main-Head">
      <tr>
           <th class="sorting width_10">Task 1</th>
           <th class="sorting width_10">Task 2</th>
           <th class="sorting width_10">Days</th>
          </tr>
     </thead>
     <tbody>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in test ">
        <!--ssss <td><input type="hidden" ng-model="objTranslationItem.slNo" >{{objTranslationItem.slNo}}</td> -->
           <td>{{objTranslationItem.tas1}}</td>
           <td>{{objTranslationItem.tas2}}</td>
           <td>{{objTranslationItem.tas3}}</td>    
  </tr>
     </tbody>
    </table>
      <br>
    </div>
    </div>
    </div>
    </div>
    </div>
    </div>
   
    