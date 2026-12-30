<div class="row">
 <div class="col-sm-12 col-md-12 col-lg-12">
 <div class="col-sm-1 col-md-1 col-lg-1">
  <select class="pagination-bottom-select input-sm form-control inline v-middle width_60p" ng-model="itemsByPage" convert-to-number>
   <option value="50">50</option>
   <option value="100">100</option>
   <option value="150">150</option>
   <option value="300">300</option>
   <option value="500">500</option>
   <option value="999999">All</option>
  </select>
 </div>
 <div class="col-sm-11 col-md-11 col-lg-11 width_90 pull-right">
  <div st-items-by-page="itemsByPage" st-pagination="" st-template="pagination.custom"></div>
 </div>
 </div><!-- /col-sm-12 -->
</div><!-- /row -->
<style>
 .pagination-bottom{
  left: 60px;
  position: relative;
  }
  .width_60p{
    width:60px;
  }
</style>